import java.util.Scanner;

public class RiskManagementCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== TRADE RISK MANAGEMENT SIMULATOR ===");

        System.out.print("Enter Account Balance (₹): ");
        double balance = sc.nextDouble();

        System.out.print("Enter Risk Percentage per Trade (%): ");
        double riskPercent = sc.nextDouble();

        System.out.print("Enter Stop Loss (points): ");
        double stopLossPoints = sc.nextDouble();

        double riskAmount = (balance * riskPercent) / 100;
        double positionSize = riskAmount / stopLossPoints;

        System.out.println("\n===== RESULT =====");
        System.out.println("Risk Amount per Trade: ₹" + riskAmount);
        System.out.println("Recommended Position Size: " + positionSize + " units");

        System.out.println("\nFollow strict risk management & trading psychology.");
        sc.close();
    }
}
