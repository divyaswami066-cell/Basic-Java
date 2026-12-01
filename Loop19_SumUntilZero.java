import java.util.Scanner;

public class Loop19_SumUntilZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sum = 0;
        int number;

        do {
            System.out.print("Enter a number (0 to stop): ");
            number = input.nextInt();
            sum = sum + number;
        } while (number != 0);

        System.out.println("Sum = " + sum);
    }
}
