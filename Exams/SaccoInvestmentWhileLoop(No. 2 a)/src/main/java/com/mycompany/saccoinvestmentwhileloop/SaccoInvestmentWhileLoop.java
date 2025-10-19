
package com.mycompany.saccoinvestmentwhileloop;


import java.util.Scanner;

public class SaccoInvestmentWhileLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double INTEREST_RATE = 0.05; // 5% interest rate 
        
        System.out.print("Enter the number of teachers (members): ");
        int numTeachers = 0;
        try {
            numTeachers = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input for number of teachers. Exiting.");
            return;
        }

        int teacherCount = 1;
        // Use a while loop to process each member
        while (teacherCount <= numTeachers) {
            System.out.print("Enter principal amount for Teacher " + teacherCount + ": UGX");
            double principal = 0;
            try {
                principal = Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount entered. Skipping calculation for Teacher " + teacherCount);
                teacherCount++; // Crucial to increment and prevent an infinite loop
                continue; 
            }
            
            // Calculate the value of investment 
            double futureValue = principal * (1 + INTEREST_RATE);
            
            System.out.printf("Investment value for Teacher %d after time frame: UGX%,.2f%n", teacherCount, futureValue);
            
            teacherCount++;
        }
    }
}