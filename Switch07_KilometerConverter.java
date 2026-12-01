import java.util.Scanner;

public class Switch07_KilometerConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter distance in kilometers: ");
        double kilometers = input.nextDouble();
        System.out.println("1. Meters  2. Centimeters  3. Miles");
        System.out.print("Choose a unit: ");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Meters = " + (kilometers * 1000));
                break;
            case 2:
                System.out.println("Centimeters = " + (kilometers * 100000));
                break;
            case 3:
                System.out.println("Miles = " + (kilometers * 0.621371));
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}
