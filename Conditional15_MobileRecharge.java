import java.util.Scanner;

public class Conditional15_MobileRecharge {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Plans: 1 = ₹199, 2 = ₹299, 3 = ₹399 (18% tax)");
        System.out.print("Choose a plan: ");
        int choice = input.nextInt();
        int price;
        switch (choice) {
            case 1: price = 199; break;
            case 2: price = 299; break;
            case 3: price = 399; break;
            default:
                System.out.println("Invalid plan.");
                return;
        }
        System.out.printf("Final recharge amount = ₹%.2f%n", price * 1.18);
    }
}
