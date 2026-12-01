import java.util.Scanner;

public class Switch08_TemperatureConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.print("Choose a conversion: ");
        int choice = input.nextInt();
        System.out.print("Enter the temperature: ");
        double temperature = input.nextDouble();

        switch (choice) {
            case 1:
                System.out.println("Fahrenheit = " + (temperature * 9 / 5 + 32));
                break;
            case 2:
                System.out.println("Celsius = " + ((temperature - 32) * 5 / 9));
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}
