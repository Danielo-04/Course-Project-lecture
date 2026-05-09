/*
 * Name: Daniel Baez-Perez
 * Date: 05/09/2026
 * Assignment: Course Project Phase #2
 *
 * Contains helper methods for calculating averages and pass/fail.
 */

import java.util.ArrayList;

public class GradeCalculator {

    public static double calculateAverage(ArrayList<Double> grades) {
        if (grades.size() == 0) {
            return 0.0;
        }

        double total = 0;

        for (double grade : grades) {
            total += grade;
        }

        return total / grades.size();
    }

    public static boolean determinePassing(double average) {
        return average >= 70.0;
    }
}