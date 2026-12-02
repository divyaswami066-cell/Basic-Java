import java.util.Scanner;

public class Number24_KeithNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();
        if (number < 10) {
            System.out.println("Not a Keith number");
            return;
        }
        int digits = 0;
        for (int value = number; value > 0; value /= 10) digits++;
        long[] sequence = new long[100];
        int value = number;
        for (int i = digits - 1; i >= 0; i--) {
            sequence[i] = value % 10;
            value /= 10;
        }
        int length = digits;
        while (length < sequence.length) {
            long next = 0;
            for (int i = length - digits; i < length; i++) next += sequence[i];
            if (next == number) {
                System.out.println("Keith number");
                return;
            }
            if (next > number) break;
            sequence[length++] = next;
        }
        System.out.println("Not a Keith number");
    }
}
