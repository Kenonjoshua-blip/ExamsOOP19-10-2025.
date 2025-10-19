import java.util.Scanner;

// NetBeans will compile and run this class successfully
public class SaccoInvestmentForLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double INTEREST_RATE = 0.05; // 5% interest rate [cite: 48]
        
        System.out.print("Enter the number of teachers (members): ");
        int numTeachers = 0;
        try {
            // Read and parse the number of teachers
            numTeachers = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input for number of teachers. Exiting.");
            return;
        }

        // Use a for loop to process each member (Q51)
        for (int i = 1; i <= numTeachers; i++) {
            System.out.print("Enter principal amount for Teacher " + i + ": UGX");
            double principal = 0;
            try {
                // Read and parse the principal amount [cite: 48]
                principal = Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount entered. Skipping calculation for Teacher " + i);
                continue; 
            }
            
            // Calculate the value of investment (Q49)
            double futureValue = principal * (1 + INTEREST_RATE);
            
            System.out.printf("Investment value for Teacher %d after time frame: UGX%,.2f%n", i, futureValue);
        }
    }
}