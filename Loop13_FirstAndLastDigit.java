import java.util.Scanner;

public class Loop13_FirstAndLastDigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int number = input.nextInt();
        int lastDigit = number % 10;
        int firstDigit = number;

        while (firstDigit >= 10) {
            firstDigit = firstDigit / 10;
        }

        System.out.println("First digit = " + firstDigit);
        System.out.println("Last digit = " + lastDigit);
    }
}
