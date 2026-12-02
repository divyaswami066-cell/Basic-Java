import java.util.Scanner;

public class Loop30_NumberToWords {
    private static final String[] WORDS = {
        "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"
    };

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        long number = input.nextLong();
        if (number == 0) {
            System.out.println("zero");
            return;
        }
        if (number < 0) System.out.print("minus ");
        int[] digits = new int[20];
        int count = 0;
        while (number != 0) {
            digits[count++] = (int) Math.abs(number % 10);
            number /= 10;
        }
        for (int i = count - 1; i >= 0; i--)
            System.out.print(WORDS[digits[i]] + (i == 0 ? "\n" : " "));
    }
}
