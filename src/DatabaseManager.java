/*
 * Name: Daniel Baez-Perez
 * Date: 05/09/2026
 * Assignment: Course Project Phase #2
 *
 * Handles SQLite database support for the Student Grade Tracker.
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class DatabaseManager {
    private final String databaseUrl = "jdbc:sqlite:students.db";

    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS Student (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                     "studentName TEXT NOT NULL, " +
                     "assignmentGrades TEXT, " +
                     "testGrades TEXT, " +
                     "averageGrade REAL, " +
                     "passing INTEGER" +
                     ");";

        try (Connection connection = DriverManager.getConnection(databaseUrl);
             Statement statement = connection.createStatement()) {

            statement.execute(sql);
            System.out.println("Student table created or already exists.\n");

        } catch (Exception e) {
            System.out.println("Error creating table: " + e.getMessage());
        }
    }

    public void addStudent(Student student) {
        String sql = "INSERT INTO Student " +
                     "(studentName, assignmentGrades, testGrades, averageGrade, passing) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(databaseUrl);
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, student.getStudentName());
            preparedStatement.setString(2, gradesToString(student.getAssignmentGrades()));
            preparedStatement.setString(3, gradesToString(student.getTestGrades()));
            preparedStatement.setDouble(4, student.calculateAverage());
            preparedStatement.setInt(5, student.isPassing() ? 1 : 0);

            preparedStatement.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    public ArrayList<Student> getAllStudents() {
        ArrayList<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM Student";

        try (Connection connection = DriverManager.getConnection(databaseUrl);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String studentName = resultSet.getString("studentName");

                Student student = new Student(id, studentName);

                String assignmentGrades = resultSet.getString("assignmentGrades");
                String testGrades = resultSet.getString("testGrades");

                loadGrades(student.getAssignmentGrades(), assignmentGrades);
                loadGrades(student.getTestGrades(), testGrades);

                students.add(student);
            }

        } catch (Exception e) {
            System.out.println("Error loading students: " + e.getMessage());
        }

        return students;
    }

    private String gradesToString(ArrayList<Double> grades) {
        String result = "";

        for (int i = 0; i < grades.size(); i++) {
            result += grades.get(i);

            if (i < grades.size() - 1) {
                result += ",";
            }
        }

        return result;
    }

    private void loadGrades(ArrayList<Double> grades, String gradeText) {
        if (gradeText == null || gradeText.isEmpty()) {
            return;
        }

        String[] gradeArray = gradeText.split(",");

        for (String grade : gradeArray) {
            grades.add(Double.parseDouble(grade));
        }
    }
}