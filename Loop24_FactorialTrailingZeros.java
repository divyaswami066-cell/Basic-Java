import java.util.Scanner;

public class Loop24_FactorialTrailingZeros {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int n = input.nextInt();
        if (n < 0) {
            System.out.println("Input cannot be negative.");
            return;
        }
        long zeros = 0;
        for (long power = 5; power <= n; power *= 5) zeros += n / power;
        System.out.println("Trailing zeros in " + n + "! = " + zeros);
    }
}
