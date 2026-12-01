import java.util.Scanner;

public class Number12_AutomorphicNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int number = input.nextInt();
        int divisor = 10;
        int digits = number;

        while (digits >= 10) {
            divisor = divisor * 10;
            digits = digits / 10;
        }

        if ((number * number) % divisor == number) {
            System.out.println("Automorphic number");
        } else {
            System.out.println("Not an automorphic number");
        }
    }
}
