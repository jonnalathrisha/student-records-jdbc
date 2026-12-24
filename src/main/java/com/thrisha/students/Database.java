package com.thrisha.students;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/** Opens JDBC connections and creates the table the first time the app runs. */
public final class Database {
    private final String url;

    public Database(String fileName) {
        this.url = "jdbc:sqlite:" + fileName;
    }

    public Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }

    public void createTableIfMissing() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS students ("
                + "roll_no TEXT PRIMARY KEY, "
                + "name TEXT NOT NULL, "
                + "department TEXT NOT NULL, "
                + "year INTEGER NOT NULL CHECK (year BETWEEN 1 AND 4), "
                + "cgpa REAL NOT NULL CHECK (cgpa BETWEEN 0 AND 10))";
        try (Connection con = connect(); Statement st = con.createStatement()) {
            st.execute(sql);
        }
    }
}
