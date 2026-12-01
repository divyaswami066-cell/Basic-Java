import java.util.Scanner;

public class Number20_NthPrime {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("N must be positive");
            return;
        }

        int count = 0;
        int number = 1;
        while (count < n) {
            number++;
            boolean prime = true;
            for (int i = 2; i < number; i++) {
                if (number % i == 0) {
                    prime = false;
                    break;
                }
            }
            if (prime) {
                count++;
            }
        }

        System.out.println("The " + n + "th prime number is " + number);
    }
}
