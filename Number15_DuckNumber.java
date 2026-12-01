import java.util.Scanner;

public class Number15_DuckNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();
        int remaining = number;
        boolean hasZero = false;

        while (remaining > 0) {
            if (remaining % 10 == 0) {
                hasZero = true;
            }
            remaining = remaining / 10;
        }

        if (number > 0 && hasZero) {
            System.out.println("Duck number");
        } else {
            System.out.println("Not a duck number");
        }
    }
}
