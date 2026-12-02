import java.util.Scanner;

public class Conditional16_QuadraticRootType {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter coefficients a, b, and c: ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        if (a == 0) {
            System.out.println("Not a quadratic equation.");
            return;
        }
        double discriminant = b * b - 4 * a * c;
        if (discriminant > 0) System.out.println("Two distinct real roots");
        else if (discriminant == 0) System.out.println("Two equal real roots");
        else System.out.println("Two complex roots");
    }
}
