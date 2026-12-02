import java.util.Scanner;

public class Loop23_NumbersWithExactlyThreeFactors {
    private static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int divisor = 2; divisor <= number / divisor; divisor++)
            if (number % divisor == 0) return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = input.nextInt();
        System.out.print("Numbers with exactly three factors: ");
        for (int root = 2; (long) root * root <= n; root++)
            if (isPrime(root)) System.out.print((root * root) + " ");
        System.out.println();
    }
}
