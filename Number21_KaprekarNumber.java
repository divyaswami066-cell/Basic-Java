import java.math.BigInteger;
import java.util.Scanner;

public class Number21_KaprekarNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        long value = input.nextLong();
        if (value < 0) {
            System.out.println("Not a Kaprekar number");
            return;
        }
        BigInteger number = BigInteger.valueOf(value);
        BigInteger square = number.multiply(number);
        BigInteger divisor = BigInteger.TEN.pow(Long.toString(value).length());
        BigInteger[] parts = square.divideAndRemainder(divisor);
        boolean kaprekar = parts[0].add(parts[1]).equals(number);
        System.out.println(kaprekar ? "Kaprekar number" : "Not a Kaprekar number");
    }
}
