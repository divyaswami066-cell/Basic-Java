import java.util.Scanner;

public class Basic13_PriceIncreasePercentage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter old and new prices: ");
        double oldPrice = input.nextDouble();
        double newPrice = input.nextDouble();
        if (oldPrice <= 0) {
            System.out.println("Old price must be greater than zero.");
            return;
        }
        double increase = (newPrice - oldPrice) * 100.0 / oldPrice;
        System.out.printf("Percentage increase = %.2f%%%n", increase);
    }
}
