import java.math.BigInteger;
import java.util.Scanner;

public class Number23_DisariumNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        String text = input.next();
        BigInteger number = new BigInteger(text);
        if (number.signum() < 0) {
            System.out.println("Not a Disarium number");
            return;
        }
        BigInteger sum = BigInteger.ZERO;
        for (int i = 0; i < text.length(); i++) {
            int digit = text.charAt(i) - '0';
            sum = sum.add(BigInteger.valueOf(digit).pow(i + 1));
        }
        System.out.println(sum.equals(number) ? "Disarium number" : "Not a Disarium number");
    }
}
