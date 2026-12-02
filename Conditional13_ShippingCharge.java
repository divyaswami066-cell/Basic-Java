import java.util.Scanner;

public class Conditional13_ShippingCharge {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter parcel weight in kg: ");
        double weight = input.nextDouble();
        if (weight <= 0) {
            System.out.println("Weight must be greater than zero.");
        } else if (weight <= 1) {
            System.out.println("Shipping charge = ₹50");
        } else if (weight <= 5) {
            System.out.println("Shipping charge = ₹100");
        } else if (weight <= 10) {
            System.out.println("Shipping charge = ₹200");
        } else {
            System.out.println("Shipping charge = ₹300");
        }
    }
}
