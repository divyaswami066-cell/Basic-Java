import java.util.Scanner;

public class Loop22_SumAlternatePositions {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = input.nextInt();
        long sum = 0;
        for (int i = 1; i <= n; i += 2) sum += i;
        System.out.println("Sum at positions 1, 3, 5, ... = " + sum);
    }
}
