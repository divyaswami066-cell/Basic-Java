import java.util.Scanner;

public class Number29_FactorPairs {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();
        if (number <= 0) {
            System.out.println("Input must be positive.");
            return;
        }
        System.out.println("Factor pairs:");
        for (int factor = 1; factor <= number / factor; factor++)
            if (number % factor == 0)
                System.out.println(factor + " x " + (number / factor));
    }
}
