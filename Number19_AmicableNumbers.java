import java.util.Scanner;

public class Number19_AmicableNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter two positive numbers: ");
        int first = input.nextInt();
        int second = input.nextInt();
        int firstSum = 0;
        int secondSum = 0;

        for (int i = 1; i < first; i++) {
            if (first % i == 0) {
                firstSum = firstSum + i;
            }
        }
        for (int i = 1; i < second; i++) {
            if (second % i == 0) {
                secondSum = secondSum + i;
            }
        }

        if (first != second && firstSum == second && secondSum == first) {
            System.out.println("Amicable numbers");
        } else {
            System.out.println("Not amicable numbers");
        }
    }
}
