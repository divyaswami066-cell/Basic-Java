import java.util.Scanner;

public class Basic12_RemainingBalance {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter available money: ");
        double balance = input.nextDouble();
        System.out.print("Enter number of products: ");
        int count = input.nextInt();
        double total = 0;
        for (int i = 1; i <= count; i++) {
            System.out.print("Enter price of product " + i + ": ");
            total += input.nextDouble();
        }
        System.out.printf("Total cost = %.2f%n", total);
        System.out.printf("Remaining balance = %.2f%n", balance - total);
    }
}
