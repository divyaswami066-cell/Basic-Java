import java.util.Scanner;
public class Switch05_ProductCategoryBill {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();
        System.out.print("Enter category (A/B/C): ");
        char category = input.next().toUpperCase().charAt(0);
        double price;
        switch (category) {
            case 'A': price = 100; break;
            case 'B': price = 50; break;
            case 'C': price = 25; break;
            default:
                System.out.println("Invalid category");
                return;
        }
        System.out.println("Final Bill = " + (quantity * price));
    }
}
