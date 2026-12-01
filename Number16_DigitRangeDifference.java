import java.util.Scanner;

public class Number16_DigitRangeDifference {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int number = input.nextInt();
        int smallest = 9;
        int largest = 0;

        if (number == 0) {
            smallest = 0;
        }

        while (number > 0) {
            int digit = number % 10;
            if (digit < smallest) {
                smallest = digit;
            }
            if (digit > largest) {
                largest = digit;
            }
            number = number / 10;
        }

        System.out.println("Difference = " + (largest - smallest));
    }
}
