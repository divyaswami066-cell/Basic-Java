import java.util.Scanner;

public class Switch09_RestaurantBill {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1. Burger ($120)  2. Pizza ($250)  3. Sandwich ($100)");
        System.out.print("Choose a food item: ");
        int choice = input.nextInt();
        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();
        int price;

        switch (choice) {
            case 1:
                price = 120;
                break;
            case 2:
                price = 250;
                break;
            case 3:
                price = 100;
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }

        System.out.println("Bill = " + (price * quantity));
    }
}
