# Student Records (Java + JDBC)

A console application for managing student records, written in Core Java with JDBC and a SQLite database. I built it to practise the full set of database operations (create, read, update, delete) from Java without any framework doing the work for me.

## Features

- Add a student with roll number, name, department, year and CGPA
- View all students in a formatted table
- Search by name (partial, case-insensitive) or find by roll number
- Update and delete records
- Input validation: no empty fields, year 1 to 4, CGPA 0 to 10, no duplicate roll numbers
- The database file and table are created automatically on first run

## Tech

- Java 17
- JDBC with `PreparedStatement` for every query
- SQLite (`sqlite-jdbc` driver), so there is no database server to install
- Maven

## Project structure

```
src/main/java/com/thrisha/students/
  App.java         console menu and input handling
  Student.java     model class for one record
  StudentDao.java  all SQL: add, find, search, update, delete
  Database.java    opens connections and creates the table
```

The SQL is kept in one class (`StudentDao`) so the menu code never touches the database directly.

## Run it

You need Java 17+ and Maven.

```bash
mvn compile exec:java
```

Records are saved in `students.db` in the project folder.

## Example

```
===== Student Records =====
1. Add student
2. View all students
3. Search by name
4. Find by roll number
5. Update student
6. Delete student
7. Exit
Choose an option: 2

Roll No      Name                      Dept       Year  CGPA
------------------------------------------------------------
101          Asha R                    CSE        3     8.70
102          Ravi Kumar                ECE        2     9.10
2 record(s).
```

The names above are sample data.

## What I practised

- Opening and closing JDBC resources safely with try-with-resources
- Using `PreparedStatement` parameters instead of joining strings into SQL
- Separating the model, the data access code and the user interface
- Handling bad input without crashing the program
