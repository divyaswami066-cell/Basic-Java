
import java.util.Scanner;

public class Billing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter bill amount: ");
        double bill = sc.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discount = sc.nextDouble();

        double discountAmount = bill * discount / 100;
        double total = bill - discountAmount;

        System.out.println("Discount amount: " + discountAmount);
        System.out.println("Final bill: " + total);

        sc.close();
    }
}
