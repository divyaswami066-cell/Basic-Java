import java.util.Scanner;
public class Number02_Armstrong {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt(), original = number, sum = 0;
        while (number != 0) {
            int digit = number % 10;
            sum = sum + digit * digit * digit;
            number = number / 10;
        }
        if (original == sum) System.out.println("Armstrong Number");
        else System.out.println("Not an Armstrong Number");
    }
}
