import java.util.Scanner;

public class Number25_PronicNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        long number = input.nextLong();
        long factor = number < 0 ? 0 : (long) Math.sqrt(number);
        while (factor > 0 && factor > number / (factor + 1)) factor--;
        while (factor + 1 > 0 && factor + 1 <= number / (factor + 2)) factor++;
        boolean pronic = number >= 0 && factor * (factor + 1) == number;
        System.out.println(pronic ? "Pronic number" : "Not a pronic number");
    }
}
