
package com.mycompany.babymealsscheduler;

public class BabyMealsScheduler {

    public static void main(String[] args) {
        // --- Given Constants ---
        final double TOTAL_PORRIDGE_LITERS = 2.0;
        final double TOTAL_MILK_LITERS = 2.0;
        final double CUP_SIZE_LITERS = 0.5;

        // Porridge Details
        final double PORRIDGE_SERVING_LITERS = CUP_SIZE_LITERS / 2.0; // 0.25 L [cite: 87, 89]
        final int PORRIDGE_WAIT_MINUTES = 45; // 
        
        // Milk Details
        final double MILK_SERVING_LITERS = CUP_SIZE_LITERS; // 0.5 L [cite: 88, 89]
        final int MILK_WAIT_MINUTES = 30; // 

        // --- Calculation for Porridge ---
        int numPorridgeServings = (int) Math.round(TOTAL_PORRIDGE_LITERS / PORRIDGE_SERVING_LITERS); // 8 servings
        // Total waiting time = (Servings - 1) * wait time
        int porridgeWaitingTime = (numPorridgeServings > 0) ? (numPorridgeServings - 1) * PORRIDGE_WAIT_MINUTES : 0; // 315 min

        // --- Calculation for Milk ---
        int numMilkServings = (int) Math.round(TOTAL_MILK_LITERS / MILK_SERVING_LITERS); // 4 servings
        int milkWaitingTime = (numMilkServings > 0) ? (numMilkServings - 1) * MILK_WAIT_MINUTES : 0; // 90 min
        
        // Total time is the sum of the time taken to complete both feeding cycles
        int totalTimeMinutes = porridgeWaitingTime + milkWaitingTime; // 405 min
        
        // --- Convert to Hours and Minutes ---
        int totalHours = totalTimeMinutes / 60;
        int remainingMinutes = totalTimeMinutes % 60;
        
        System.out.println("--- Baby Feeding Schedule Analysis ---");
        System.out.printf("Porridge Servings: %d (Total Wait: %d min)%n", numPorridgeServings, porridgeWaitingTime);
        System.out.printf("Milk Servings: %d (Total Wait: %d min)%n", numMilkServings, milkWaitingTime);
        
        System.out.println("\nTime it will take for the baby to finish both (total waiting time):");
        System.out.printf("%d minutes (or %d hours and %d minutes).%n", totalTimeMinutes, totalHours, remainingMinutes);
    }
}