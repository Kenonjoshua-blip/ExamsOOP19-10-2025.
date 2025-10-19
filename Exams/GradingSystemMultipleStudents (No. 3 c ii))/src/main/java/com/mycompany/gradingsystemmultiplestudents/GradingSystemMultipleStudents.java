
package com.mycompany.gradingsystemmultiplestudents;

import java.util.Scanner;

public class GradingSystemMultipleStudents {
    
    // Re-use the grading functions from part (i)
    public static int getGrade(int score) {
        if (score >= 80) return 1; 
        if (score >= 75) return 2; 
        if (score >= 66) return 3; 
        if (score >= 60) return 4; 
        if (score >= 50) return 5; 
        if (score >= 45) return 6; 
        if (score >= 35) return 7; 
        if (score >= 30) return 8; 
        return 9;                  
    }
    
    public static String getRemark(int grade) {
        if (grade >= 1 && grade <= 2) return "Distinction";
        if (grade >= 3 && grade <= 6) return "Credit";
        if (grade >= 7 && grade <= 8) return "Pass";
        return "Fail"; 
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int NUM_STUDENTS = 5; 
        
        // gradeCounts[0] stores count for Grade 1, gradeCounts[8] for Grade 9.
        int[] gradeCounts = new int[9]; 
        int studentCount = 0;

        // Accept and process scores for five (5) students using a while loop (Q81)
        while (studentCount < NUM_STUDENTS) {
            studentCount++; 
            System.out.print("\nEnter score for Student " + studentCount + " (out of 100): ");
            
            int score = -1;
            try {
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                     System.out.println("No input provided. Skipping student.");
                     studentCount--; // Decrement count so user can re-attempt the student
                     continue; 
                }
                score = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Skipping student.");
                studentCount--; // Decrement count
                continue;
            }

            if (score < 0 || score > 100) {
                System.out.println("Error: Score must be between 0 and 100. Skipping student.");
                studentCount--; // Decrement count
                continue;
            }

            int grade = getGrade(score);
            String remark = getRemark(grade);
            
            // Increment the count for the determined grade
            gradeCounts[grade - 1]++;
            
            System.out.println("Student " + studentCount + " Result: Score: " + score + " | Grade: " + grade + " | Remark: " + remark);
        }

        // Display a summary showing how many students scored each grade (Q82)
        System.out.println("\n--- Grading Summary ---");
        System.out.println("Total Students Processed: " + NUM_STUDENTS);
        for (int i = 0; i < gradeCounts.length; i++) {
            int gradeNum = i + 1;
            System.out.printf("Grade %d (%s): %d student(s)%n", 
                               gradeNum, 
                               getRemark(gradeNum), 
                               gradeCounts[i]); 
        }
        scanner.close();
    }
}