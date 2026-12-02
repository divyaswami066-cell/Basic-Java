import java.util.Scanner;

public class Switch13_FoodOrder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1. Idli ₹40  2. Dosa ₹70  3. Sandwich ₹90  4. Pizza ₹150");
        System.out.print("Choose an item: ");
        int choice = input.nextInt();
        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();
        int price;
        switch (choice) {
            case 1: price = 40; break;
            case 2: price = 70; break;
            case 3: price = 90; break;
            case 4: price = 150; break;
            default:
                System.out.println("Invalid food item.");
                return;
        }
        if (quantity <= 0) {
            System.out.println("Quantity must be positive.");
            return;
        }
        System.out.println("Bill = ₹" + (price * quantity));
    }
}
