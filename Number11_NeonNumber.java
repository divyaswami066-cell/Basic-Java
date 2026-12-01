import java.util.Scanner;

public class Number11_NeonNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int number = input.nextInt();
        int square = number * number;
        int sum = 0;

        while (square > 0) {
            sum = sum + square % 10;
            square = square / 10;
        }

        if (sum == number) {
            System.out.println("Neon number");
        } else {
            System.out.println("Not a neon number");
        }
    }
}
