
package StudentGradeCalculator;

import java.util.Scanner;


public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("how many subject:");
        int sub = scanner.nextInt();

        int totalsubMarks = 0;

        
        for (int i = 1; i <= sub; i++) {
            System.out.print("Enter marks of subject " + i + ": ");
            int marks = scanner.nextInt();
            totalsubMarks += marks;
        }

        
        double per = (double) totalsubMarks / sub;

       
        String grade;
        if (per >= 90) {
            grade = "grade A";
        } else if (per >= 75) {
            grade = "grade B";
        } else if (per >= 60) {
            grade = "grade C";
        } else if (per >= 40) {
            grade = "grade D";
        } else {
            grade = "grade F";
        }

       
        System.out.println("\n---- Result ----");
        System.out.println("Total subject Marks: " + totalsubMarks);
        System.out.println("Percentage: " + per + "%");
        System.out.println("Grade: " + grade);

    }
}
