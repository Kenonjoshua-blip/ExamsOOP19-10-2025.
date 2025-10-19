

package com.mycompany.gradingsystemsinglestudent;

import java.util.Scanner;

public class GradingSystemSingleStudent {
    
    // Function to determine the grade using if-else-if statements (Q78)
    public static int getGrade(int score) {
        if (score >= 80) return 1;    // 80 – 100: Distinction
        if (score >= 75) return 2;    // 75 – 79: Distinction
        if (score >= 66) return 3;    // 66 – 74: Credit
        if (score >= 60) return 4;    // 60 – 65: Credit
        if (score >= 50) return 5;    // 50 – 59: Credit
        if (score >= 45) return 6;    // 45 – 49: Credit
        if (score >= 35) return 7;    // 35 – 44: Pass
        if (score >= 30) return 8;    // 30 – 34: Pass
        return 9;                     // 0 – 29: Fail
    }
    
    // Function to determine the remark based on the grade
    public static String getRemark(int grade) {
        if (grade >= 1 && grade <= 2) return "Distinction";
        if (grade >= 3 && grade <= 6) return "Credit";
        if (grade >= 7 && grade <= 8) return "Pass";
        return "Fail"; // Grade 9
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student’s score out of 100: "); // Prompt the user (Q77)
        
        int score = -1;
        try {
            score = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter an integer score.");
            return;
        }

        if (score < 0 || score > 100) {
            System.out.println("Error: Score must be between 0 and 100 inclusive.");
            return;
        }

        int grade = getGrade(score); 
        String remark = getRemark(grade);

        // Displays the score, grade, and remark (Q79)
        System.out.println("\n--- Student Result ---");
        System.out.println("Score: " + score);
        System.out.println("Grade: " + grade);
        System.out.println("Remark: " + remark);
    }
}