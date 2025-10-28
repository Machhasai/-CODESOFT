import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Student Grade Calculator ---");

        // 1. Input: Get the number of subjects
        System.out.print("Enter the number of subjects: ");
        int numSubjects = 0;
        if (scanner.hasNextInt()) {
            numSubjects = scanner.nextInt();
            if (numSubjects <= 0) {
                System.out.println("Number of subjects must be greater than zero. Exiting.");
                return;
            }
        } else {
            System.out.println("Invalid input. Exiting.");
            return;
        }

        int totalMarks = 0;
        final int MAX_MARKS_PER_SUBJECT = 100; // Assuming marks are out of 100

        // Input: Take marks obtained in each subject.
        for (int i = 1; i <= numSubjects; i++) {
            int marks;
            while (true) {
                System.out.print("Enter marks obtained in subject " + i + " (out of " + MAX_MARKS_PER_SUBJECT + "): ");
                if (scanner.hasNextInt()) {
                    marks = scanner.nextInt();
                    if (marks >= 0 && marks <= MAX_MARKS_PER_SUBJECT) {
                        totalMarks += marks; // Calculate Total Marks
                        break;
                    } else {
                        System.out.println("Marks must be between 0 and " + MAX_MARKS_PER_SUBJECT + ".");
                    }
                } else {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.next(); // Consume invalid input
                }
            }
        }

        // Calculate Average Percentage
        double averagePercentage = (double) totalMarks / numSubjects;

        // Grade Calculation
        String grade = calculateGrade(averagePercentage);

        // Display Results
        System.out.println("\n--- Results ---");
        System.out.println("Total Marks: " + totalMarks + " / " + (numSubjects * MAX_MARKS_PER_SUBJECT));
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade: " + grade);

        scanner.close();
    }

    /**
     * Assigns a grade based on the average percentage.
     */
    private static String calculateGrade(double avgPercentage) {
        if (avgPercentage >= 90) {
            return "A+";
        } else if (avgPercentage >= 80) {
            return "A";
        } else if (avgPercentage >= 70) {
            return "B";
        } else if (avgPercentage >= 60) {
            return "C";
        } else if (avgPercentage >= 50) {
            return "D";
        } else {
            return "F (Fail)";
        }
    }
}