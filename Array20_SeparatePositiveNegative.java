import java.util.Scanner;

public class Array20_SeparatePositiveNegative {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int[] positive = new int[size];
        int[] negative = new int[size];
        int positiveCount = 0;
        int negativeCount = 0;

        for (int i = 0; i < size; i++) {
            System.out.print("Enter an element: ");
            int number = input.nextInt();
            if (number > 0) {
                positive[positiveCount] = number;
                positiveCount++;
            } else if (number < 0) {
                negative[negativeCount] = number;
                negativeCount++;
            }
        }

        System.out.print("Positive numbers: ");
        for (int i = 0; i < positiveCount; i++) {
            System.out.print(positive[i] + " ");
        }
        System.out.print("\nNegative numbers: ");
        for (int i = 0; i < negativeCount; i++) {
            System.out.print(negative[i] + " ");
        }
        System.out.println();
    }
}
