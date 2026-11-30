import java.util.Scanner;
public class Number10_StrongNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt(), original = number, sum = 0;
        while (number != 0) {
            int digit = number % 10, factorial = 1;
            for (int i = 1; i <= digit; i++) factorial = factorial * i;
            sum = sum + factorial;
            number = number / 10;
        }
        if (original == sum) System.out.println("Strong Number");
        else System.out.println("Not a Strong Number");
    }
}
