import java.util.Scanner;

public class Basic17_MinimumNotes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative whole-rupee amount: ");
        int amount = input.nextInt();
        if (amount < 0) {
            System.out.println("Amount cannot be negative.");
            return;
        }
        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        for (int denomination : denominations) {
            int count = amount / denomination;
            if (count > 0) {
                System.out.println("₹" + denomination + " notes: " + count);
                amount %= denomination;
            }
        }
    }
}
