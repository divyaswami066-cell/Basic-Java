import java.util.Scanner;

public class Number22_SmithNumber {
    private static int digitSum(int number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer greater than 1: ");
        int number = input.nextInt();
        if (number <= 1) {
            System.out.println("Not a Smith number");
            return;
        }
        int remaining = number;
        int factorDigitSum = 0;
        for (int factor = 2; factor <= remaining / factor; factor++) {
            while (remaining % factor == 0) {
                factorDigitSum += digitSum(factor);
                remaining /= factor;
            }
        }
        if (remaining > 1) factorDigitSum += digitSum(remaining);
        boolean smith = remaining != number && factorDigitSum == digitSum(number);
        System.out.println(smith ? "Smith number" : "Not a Smith number");
    }
}
