import java.util.Scanner;

public class Switch06_AreaCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1. Circle  2. Rectangle  3. Triangle");
        System.out.print("Choose a shape: ");
        int choice = input.nextInt();
        double area;

        switch (choice) {
            case 1:
                System.out.print("Enter radius: ");
                double radius = input.nextDouble();
                area = 3.14 * radius * radius;
                break;
            case 2:
                System.out.print("Enter length and width: ");
                double length = input.nextDouble();
                double width = input.nextDouble();
                area = length * width;
                break;
            case 3:
                System.out.print("Enter base and height: ");
                double base = input.nextDouble();
                double height = input.nextDouble();
                area = 0.5 * base * height;
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }

        System.out.println("Area = " + area);
    }
}
