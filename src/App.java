/*
 * Name: Daniel Baez-Perez
 * Date: 05/09/2026
 * Assignment: Course Project Phase #2
 *
 * Main application class for the Student Grade Tracker.
*/

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        System.out.println("Daniel Baez-Perez - Student Grade Tracker Phase #2\n");

        DatabaseManager database = new DatabaseManager();
        database.createTable();

        Student student1 = new Student("John Smith");
        student1.addAssignmentGrade(90);
        student1.addAssignmentGrade(85);
        student1.addTestGrade(88);
        student1.addTestGrade(92);

        Student student2 = new Student("Maria Lopez");
        student2.addAssignmentGrade(70);
        student2.addAssignmentGrade(75);
        student2.addTestGrade(68);
        student2.addTestGrade(72);

        database.addStudent(student1);
        database.addStudent(student2);

        ArrayList<Student> students = database.getAllStudents();

        System.out.println("Students Loaded From Database:\n");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}