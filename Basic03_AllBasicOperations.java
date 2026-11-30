import java.util.Scanner;
public class Basic03_AllBasicOperations {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = input.nextInt();
        System.out.print("Enter second number: ");
        int b = input.nextInt();
        System.out.println("Addition = " + (a + b));
        System.out.println("Subtraction = " + (a - b));
        System.out.println("Multiplication = " + (a * b));
        if (b != 0)
            System.out.println("Division = " + ((double) a / b));
        else
            System.out.println("Division = Cannot divide by zero");
    }
}
