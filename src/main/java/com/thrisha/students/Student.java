package com.thrisha.students;

/** One row of the students table. */
public class Student {
    private final String rollNo;
    private final String name;
    private final String department;
    private final int year;
    private final double cgpa;

    public Student(String rollNo, String name, String department, int year, double cgpa) {
        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
        this.year = year;
        this.cgpa = cgpa;
    }

    public String getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public int getYear() { return year; }
    public double getCgpa() { return cgpa; }
}
