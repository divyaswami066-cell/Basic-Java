
import java.util.Scanner;

public class Petrol {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter distance in km: ");
        double distance = sc.nextDouble();

        System.out.print("Enter mileage in km/litre: ");
        double mileage = sc.nextDouble();

        System.out.print("Enter fuel price per litre: ");
        double price = sc.nextDouble();

        double fuel = distance / mileage;
        double cost = fuel * price;

        System.out.printf("Fuel required: %.2f litres%n", fuel);
        System.out.printf("Total fuel cost: Rs. %.2f%n", cost);

        sc.close();
    }
}
