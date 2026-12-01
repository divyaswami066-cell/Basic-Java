import java.util.Scanner;

public class Loop18_PowerWithoutMathPow {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter base and non-negative exponent: ");
        int base = input.nextInt();
        int exponent = input.nextInt();

        if (exponent < 0) {
            System.out.println("Exponent must be non-negative");
            return;
        }

        int answer = 1;
        for (int i = 1; i <= exponent; i++) {
            answer = answer * base;
        }

        System.out.println("Answer = " + answer);
    }
}
