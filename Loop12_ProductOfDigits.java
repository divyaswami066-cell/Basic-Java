import java.util.Scanner;

public class Loop12_ProductOfDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int number = input.nextInt();
        int product = 1;

        if (number == 0) {
            product = 0;
        } else {
            while (number > 0) {
                product = product * (number % 10);
                number = number / 10;
            }
        }

        System.out.println("Product of digits = " + product);
    }
}
