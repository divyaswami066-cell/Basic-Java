import java.util.Scanner;

public class Number26_LargestPrimeDigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        long number = input.nextLong();
        int largest = -1;
        while (number != 0) {
            int digit = (int) Math.abs(number % 10);
            if (digit == 2 || digit == 3 || digit == 5 || digit == 7)
                largest = Math.max(largest, digit);
            number /= 10;
        }
        if (largest == -1) System.out.println("No prime digit found");
        else System.out.println("Largest prime digit = " + largest);
    }
}
