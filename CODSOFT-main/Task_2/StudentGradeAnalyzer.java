package Task_2;

import java.util.Scanner;

/*
 * ---------------------------------------------------------------
 *  Student Grade Analyzer 
 *  Author: priya dharshini  (Intern Project)
 *  Date: April 2026
 *  Description:
 *     A modular Java program that calculates total marks, average
 *     percentage, and grade from user input. Designed for clarity
 *     and reusability — not your typical one-file code.
 * ---------------------------------------------------------------
 */

public class StudentGradeAnalyzer {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n WELCOME TO STUDENT GRADE ANALYZER ");
        System.out.println("----------------------------------------");

        System.out.print("Enter the number of subjects: ");
        int numSubjects = scanner.nextInt();

        // Input validation
        if (numSubjects <= 0) {
            System.out.println(" Invalid number of subjects. Exiting program.");
            return;
        }

        double[] marks = new double[numSubjects];
        double total = 0;

        // Step 1: Input marks
        for (int i = 0; i < numSubjects; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + " (out of 100): ");
            marks[i] = getValidMark(scanner); // custom validation method
            total += marks[i];
        }

        // Step 2: Calculate total and average
        double average = total / numSubjects;

        // Step 3: Determine grade
        char grade = calculateGrade(average);

        // Step 4: Display final report
        displayResult(total, average, grade);

        scanner.close();
    }

    // Function to validate input marks
    private static double getValidMark(Scanner scanner) {
        double mark;
        while (true) {
            mark = scanner.nextDouble();
            if (mark >= 0 && mark <= 100) {
                break;
            } else {
                System.out.print(" Invalid mark! Enter a value between 0 and 100: ");
            }
        }
        return mark;
    }

    // Function to assign grade based on average
    private static char calculateGrade(double avg) {
        if (avg >= 90) return 'A';
        else if (avg >= 80) return 'B';
        else if (avg >= 70) return 'C';
        else if (avg >= 60) return 'D';
        else return 'F';
    }

    // Function to display the report
    private static void displayResult(double total, double average, char grade) {
        System.out.println("\n FINAL REPORT ");
        System.out.println("--------------------------");
        System.out.printf("Total Marks Obtained : %.2f%n", total);
        System.out.printf("Average Percentage   : %.2f%%%n", average);
        System.out.println("Grade Assigned       : " + grade);

        // Add unique motivational feedback
        switch (grade) {
            case 'A':
                System.out.println(" Excellent work! Keep it up!");
                break;
            case 'B':
                System.out.println(" Good job! You're close to excellence.");
                break;
            case 'C':
                System.out.println(" Fair effort. Aim higher next time!");
                break;
            case 'D':
                System.out.println(" You can improve with a little more practice!");
                break;
            default:
                System.out.println(" Don't give up! Failure is the first step to success!");
        }
    }
}
