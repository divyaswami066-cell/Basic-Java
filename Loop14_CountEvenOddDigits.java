import java.util.Scanner;

public class Loop14_CountEvenOddDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int number = input.nextInt();
        int even = 0;
        int odd = 0;

        if (number == 0) {
            even = 1;
        } else {
            while (number > 0) {
                int digit = number % 10;
                if (digit % 2 == 0) {
                    even++;
                } else {
                    odd++;
                }
                number = number / 10;
            }
        }

        System.out.println("Even digits = " + even);
        System.out.println("Odd digits = " + odd);
    }
}
