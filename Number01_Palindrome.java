import java.util.Scanner;
public class Number01_Palindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt(), original = number, reverse = 0;
        while (number != 0) { reverse = reverse * 10 + number % 10; number = number / 10; }
        if (original == reverse) System.out.println("Palindrome");
        else System.out.println("Not a Palindrome");
    }
}
