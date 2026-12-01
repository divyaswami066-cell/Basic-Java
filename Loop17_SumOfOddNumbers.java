import java.util.Scanner;

public class Loop17_SumOfOddNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = input.nextInt();
        int sum = 0;

        for (int i = 1; i <= n; i += 2) {
            sum = sum + i;
        }

        System.out.println("Sum of odd numbers = " + sum);
    }
}
