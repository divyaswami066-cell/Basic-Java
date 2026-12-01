import java.util.Scanner;
public class Gst {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter price: ");
        double price = sc.nextDouble();
        System.out.print("Enter GST percentage: ");
        double gstPercentage = sc.nextDouble();
        double gstAmount = (price * gstPercentage) / 100;
        double totalPrice = price + gstAmount;
        System.out.println("GST Amount: " + gstAmount);
        System.out.println("Total Price: " + totalPrice);
        sc.close();
    }
}
