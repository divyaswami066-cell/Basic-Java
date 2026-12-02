import java.util.Scanner;

public class Switch10_AreaMenu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1. Square  2. Circle  3. Rectangle  4. Trapezium");
        System.out.print("Choose a shape: ");
        int choice = input.nextInt();
        double area;
        switch (choice) {
            case 1:
                System.out.print("Enter side: ");
                double side = input.nextDouble();
                area = side * side;
                break;
            case 2:
                System.out.print("Enter radius: ");
                double radius = input.nextDouble();
                area = Math.PI * radius * radius;
                break;
            case 3:
                System.out.print("Enter length and width: ");
                area = input.nextDouble() * input.nextDouble();
                break;
            case 4:
                System.out.print("Enter parallel sides and height: ");
                double a = input.nextDouble();
                double b = input.nextDouble();
                double height = input.nextDouble();
                area = (a + b) * height / 2.0;
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }
        System.out.printf("Area = %.2f%n", area);
    }
}
