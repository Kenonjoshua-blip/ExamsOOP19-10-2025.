
package com.mycompany.telecombillingsystem;

public class TelecomBillingSystem {

    public static void main(String[] args) {
        // --- Constants ---
        final double INITIAL_LOAD_UGX = 10000.00; // 
        final double TAX_RATE = 0.10; // 10% 
        final double CALL_RATE_PER_SECOND_UGX = 200.00; // 
        final int CALL_DURATION_MINUTES = 5; // 
        final int SECONDS_PER_MINUTE = 60;

        // 1. Calculate Balance after Tax
        double taxAmount = INITIAL_LOAD_UGX * TAX_RATE;
        double balanceAfterTax = INITIAL_LOAD_UGX - taxAmount;

        // 2. Calculate Call Cost
        int callDurationSeconds = CALL_DURATION_MINUTES * SECONDS_PER_MINUTE;
        double callCost = callDurationSeconds * CALL_RATE_PER_SECOND_UGX; // 300 * 200 = 60000.00

        // 3. Calculate Final Balance
        double finalBalance = balanceAfterTax - callCost;

        // --- Display Results ---
        System.out.println("--- Telecom Billing Summary ---");
        System.out.printf("Initial Load: UGX %,.2f%n", INITIAL_LOAD_UGX);
        System.out.printf("Tax (10%%): UGX %,.2f%n", taxAmount);
        System.out.printf("Balance after Tax: UGX %,.2f%n", balanceAfterTax);
        
        System.out.println("\n--- Call Details ---");
        System.out.printf("Call Duration: %d minutes (%d seconds)%n", CALL_DURATION_MINUTES, callDurationSeconds);
        System.out.printf("Call Cost: UGX %,.2f%n", callCost);
        
        System.out.println("\n--- Final Balance ---");
        System.out.printf("Final Balance: UGX %,.2f%n", finalBalance);

        if (finalBalance < 0) {
            System.out.println("Note: The user has a negative balance/debt due to the high call cost.");
        }
    }
}