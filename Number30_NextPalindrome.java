import java.math.BigInteger;
import java.util.Scanner;

public class Number30_NextPalindrome {
    private static boolean isPalindrome(BigInteger number) {
        String text = number.toString();
        int left = 0;
        int right = text.length() - 1;
        while (left < right)
            if (text.charAt(left++) != text.charAt(right--)) return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        BigInteger number = input.nextBigInteger();
        BigInteger candidate = number.add(BigInteger.ONE);
        while (!isPalindrome(candidate)) candidate = candidate.add(BigInteger.ONE);
        System.out.println("Next palindrome = " + candidate);
    }
}
