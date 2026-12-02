import java.util.Scanner;

public class Number27_SumPrimeFactors {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer greater than 1: ");
        int number = input.nextInt();
        if (number <= 1) {
            System.out.println("Input must be greater than 1.");
            return;
        }
        int remaining = number;
        long sum = 0;
        for (int factor = 2; factor <= remaining / factor; factor++) {
            while (remaining % factor == 0) {
                sum += factor;
                remaining /= factor;
            }
        }
        if (remaining > 1) sum += remaining;
        System.out.println("Sum of prime factors (with multiplicity) = " + sum);
    }
}
