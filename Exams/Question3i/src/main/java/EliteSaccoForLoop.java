import java.util.Scanner;

public class EliteSaccoForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Elite SACCO Investment (For Loop) ===");
        System.out.print("Enter number of members: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("\nEnter principal amount for member " + i + ": ");
            double principal = sc.nextDouble();

            System.out.print("Enter time in years: ");
            int years = sc.nextInt();

            double rate = 5.0;
            double investmentValue = principal * (1 + (rate * years) / 100);

            System.out.printf("Member %d: Final Investment = %.2f UGX%n", i, investmentValue);
        }

        sc.close();
    }
}
