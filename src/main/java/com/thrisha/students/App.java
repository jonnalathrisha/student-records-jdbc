package com.thrisha.students;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/** Console menu for the student records app. */
public class App {
    private final Scanner in = new Scanner(System.in);
    private final StudentDao dao;

    public App(StudentDao dao) {
        this.dao = dao;
    }

    public static void main(String[] args) {
        Database db = new Database(args.length > 0 ? args[0] : "students.db");
        try {
            db.createTableIfMissing();
        } catch (SQLException e) {
            System.out.println("Could not open the database: " + e.getMessage());
            return;
        }
        new App(new StudentDao(db)).run();
    }

    private void run() {
        while (true) {
            System.out.println();
            System.out.println("===== Student Records =====");
            System.out.println("1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Search by name");
            System.out.println("4. Find by roll number");
            System.out.println("5. Update student");
            System.out.println("6. Delete student");
            System.out.println("7. Exit");
            String choice = ask("Choose an option: ");
            try {
                switch (choice) {
                    case "1" -> add();
                    case "2" -> print(dao.findAll());
                    case "3" -> print(dao.searchByName(ask("Name or part of a name: ")));
                    case "4" -> find();
                    case "5" -> update();
                    case "6" -> delete();
                    case "7" -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Please enter a number from 1 to 7.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private void add() throws SQLException {
        String rollNo = askRequired("Roll number: ");
        if (dao.findByRollNo(rollNo).isPresent()) {
            System.out.println("A student with that roll number already exists.");
            return;
        }
        dao.add(readDetails(rollNo));
        System.out.println("Student added.");
    }

    private void find() throws SQLException {
        Optional<Student> s = dao.findByRollNo(askRequired("Roll number: "));
        if (s.isPresent()) {
            print(List.of(s.get()));
        } else {
            System.out.println("No student found with that roll number.");
        }
    }

    private void update() throws SQLException {
        String rollNo = askRequired("Roll number to update: ");
        if (dao.findByRollNo(rollNo).isEmpty()) {
            System.out.println("No student found with that roll number.");
            return;
        }
        System.out.println("Enter the new details.");
        dao.update(readDetails(rollNo));
        System.out.println("Student updated.");
    }

    private void delete() throws SQLException {
        boolean removed = dao.delete(askRequired("Roll number to delete: "));
        System.out.println(removed ? "Student deleted." : "No student found with that roll number.");
    }

    private Student readDetails(String rollNo) {
        String name = askRequired("Name: ");
        String department = askRequired("Department: ");
        int year = (int) askNumber("Year (1-4): ", 1, 4, true);
        double cgpa = askNumber("CGPA (0-10): ", 0, 10, false);
        return new Student(rollNo, name, department, year, cgpa);
    }

    private void print(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.println();
        System.out.printf("%-12s %-25s %-10s %-5s %s%n", "Roll No", "Name", "Dept", "Year", "CGPA");
        System.out.println("-".repeat(60));
        for (Student s : students) {
            System.out.printf("%-12s %-25s %-10s %-5d %.2f%n",
                    s.getRollNo(), s.getName(), s.getDepartment(), s.getYear(), s.getCgpa());
        }
        System.out.println(students.size() + " record(s).");
    }

    private String ask(String prompt) {
        System.out.print(prompt);
        return in.hasNextLine() ? in.nextLine().trim() : "7";
    }

    private String askRequired(String prompt) {
        while (true) {
            String value = ask(prompt);
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This cannot be empty.");
        }
    }

    private double askNumber(String prompt, double min, double max, boolean whole) {
        while (true) {
            String value = ask(prompt);
            try {
                double n = whole ? Integer.parseInt(value) : Double.parseDouble(value);
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {
                // fall through to the message below
            }
            System.out.printf("Enter a %s from %.0f to %.0f.%n", whole ? "whole number" : "number", min, max);
        }
    }
}
