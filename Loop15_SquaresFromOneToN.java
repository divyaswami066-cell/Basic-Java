import java.util.Scanner;

public class Loop15_SquaresFromOneToN {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println(i + " squared = " + (i * i));
        }
    }
}
