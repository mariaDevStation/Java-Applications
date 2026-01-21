import java.util.Scanner;

public class BudgetTracker {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your total budget: ");
        double budget = scanner.nextDouble();

        System.out.print("Enter amount spent: ");
        double spent = scanner.nextDouble();

        // Basic validation
        if (budget <= 0) {
            System.out.println("Budget must be greater than zero.");
            return;
        }

        if (spent < 0) {
            System.out.println("Spent amount cannot be negative.");
            return;
        }

        double remaining = budget - spent;
        double percentageUsed = (spent / budget) * 100;

        System.out.println("\n--- Budget Summary ---");
        System.out.printf("Budget: %.2f%n", budget);
        System.out.printf("Spent: %.2f%n", spent);
        System.out.printf("Remaining: %.2f%n", remaining);
        System.out.printf("Used: %.2f%%%n", percentageUsed);

        // Condition handling
        if (spent > budget) {
            System.out.println("Status: Over budget!");
        } else if (percentageUsed >= 90) {
            System.out.println("Status: Close to budget limit.");
        } else {
            System.out.println("Status: Within budget.");
        }
    }
}
