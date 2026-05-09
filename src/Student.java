/*
 * Name: Daniel Baez-Perez
 * Date: 05/09/2026
 * Assignment: Course Project Phase #2
 *
 * Represents a student and stores their grades.
 */

import java.util.ArrayList;

public class Student {
    private int id;
    private String studentName;
    private ArrayList<Double> assignmentGrades;
    private ArrayList<Double> testGrades;

    public Student() {
        this("Unknown Student");
    }

    public Student(String studentName) {
        this.studentName = studentName;
        assignmentGrades = new ArrayList<>();
        testGrades = new ArrayList<>();
    }

    public Student(int id, String studentName) {
        this.id = id;
        this.studentName = studentName;
        assignmentGrades = new ArrayList<>();
        testGrades = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void addAssignmentGrade(double grade) {
        assignmentGrades.add(grade);
    }

    public void addTestGrade(double grade) {
        testGrades.add(grade);
    }

    public ArrayList<Double> getAssignmentGrades() {
        return assignmentGrades;
    }

    public ArrayList<Double> getTestGrades() {
        return testGrades;
    }

    public double calculateAverage() {
        ArrayList<Double> allGrades = new ArrayList<>();
        allGrades.addAll(assignmentGrades);
        allGrades.addAll(testGrades);

        return GradeCalculator.calculateAverage(allGrades);
    }

    public boolean isPassing() {
        return GradeCalculator.determinePassing(calculateAverage());
    }

    @Override
    public String toString() {
        String status = isPassing() ? "Passing" : "Failing";

        return String.format(
            "Student ID: %d%n" +
            "Student Name: %s%n" +
            "Assignment Grades: %s%n" +
            "Test Grades: %s%n" +
            "Average Grade: %.2f%n" +
            "Status: %s%n",
            id,
            studentName,
            assignmentGrades,
            testGrades,
            calculateAverage(),
            status
        );
    }
}