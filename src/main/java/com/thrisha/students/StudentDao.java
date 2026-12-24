package com.thrisha.students;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** All SQL for the students table lives here. Every query uses a PreparedStatement. */
public class StudentDao {
    private final Database db;

    public StudentDao(Database db) {
        this.db = db;
    }

    public void add(Student s) throws SQLException {
        String sql = "INSERT INTO students (roll_no, name, department, year, cgpa) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = db.connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getRollNo());
            ps.setString(2, s.getName());
            ps.setString(3, s.getDepartment());
            ps.setInt(4, s.getYear());
            ps.setDouble(5, s.getCgpa());
            ps.executeUpdate();
        }
    }

    public List<Student> findAll() throws SQLException {
        String sql = "SELECT roll_no, name, department, year, cgpa FROM students ORDER BY roll_no";
        try (Connection con = db.connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            return read(ps);
        }
    }

    public List<Student> searchByName(String part) throws SQLException {
        String sql = "SELECT roll_no, name, department, year, cgpa FROM students "
                + "WHERE LOWER(name) LIKE ? ORDER BY name";
        try (Connection con = db.connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + part.toLowerCase() + "%");
            return read(ps);
        }
    }

    public Optional<Student> findByRollNo(String rollNo) throws SQLException {
        String sql = "SELECT roll_no, name, department, year, cgpa FROM students WHERE roll_no = ?";
        try (Connection con = db.connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rollNo);
            List<Student> found = read(ps);
            return found.isEmpty() ? Optional.empty() : Optional.of(found.get(0));
        }
    }

    /** Returns true when a row was changed. */
    public boolean update(Student s) throws SQLException {
        String sql = "UPDATE students SET name = ?, department = ?, year = ?, cgpa = ? WHERE roll_no = ?";
        try (Connection con = db.connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getDepartment());
            ps.setInt(3, s.getYear());
            ps.setDouble(4, s.getCgpa());
            ps.setString(5, s.getRollNo());
            return ps.executeUpdate() > 0;
        }
    }

    /** Returns true when a row was deleted. */
    public boolean delete(String rollNo) throws SQLException {
        String sql = "DELETE FROM students WHERE roll_no = ?";
        try (Connection con = db.connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rollNo);
            return ps.executeUpdate() > 0;
        }
    }

    private List<Student> read(PreparedStatement ps) throws SQLException {
        List<Student> list = new ArrayList<>();
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Student(
                        rs.getString("roll_no"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getInt("year"),
                        rs.getDouble("cgpa")));
            }
        }
        return list;
    }
}
