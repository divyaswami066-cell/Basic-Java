import java.util.Scanner;

public class Number14_SpyNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int number = input.nextInt();
        int sum = 0;
        int product = 1;

        if (number == 0) {
            sum = 0;
            product = 0;
        } else {
            while (number > 0) {
                int digit = number % 10;
                sum = sum + digit;
                product = product * digit;
                number = number / 10;
            }
        }

        if (sum == product) {
            System.out.println("Spy number");
        } else {
            System.out.println("Not a spy number");
        }
    }
}
