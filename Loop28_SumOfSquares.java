import java.util.Scanner;

public class Loop28_SumOfSquares {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int n = input.nextInt();
        long sum = 0;
        for (int i = 1; i <= n; i++) sum += (long) i * i;
        System.out.println("Sum of squares = " + sum);
    }
}
