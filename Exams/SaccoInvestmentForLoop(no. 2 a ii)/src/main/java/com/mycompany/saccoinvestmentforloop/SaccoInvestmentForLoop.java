
package com.mycompany.saccoinvestmentforloop;

import java.util.Scanner;

public class SaccoInvestmentForLoop {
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

        // Use a for loop to process each member
        for (int i = 1; i <= numTeachers; i++) {
            System.out.print("Enter principal amount for Teacher " + i + ": UGX");
            double principal = 0;
            try {
                principal = Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount entered. Skipping calculation for Teacher " + i);
                continue; 
            }
            
            // Calculate the value of investment 
            double futureValue = principal * (1 + INTEREST_RATE);
            
            System.out.printf("Investment value for Teacher %d after time frame: UGX%,.2f%n", i, futureValue);
        }
    }
}