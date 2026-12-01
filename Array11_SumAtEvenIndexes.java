import java.util.Scanner;

public class Array11_SumAtEvenIndexes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int[] numbers = new int[size];
        int sum = 0;

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + i + ": ");
            numbers[i] = input.nextInt();
            if (i % 2 == 0) {
                sum = sum + numbers[i];
            }
        }

        System.out.println("Sum at even indexes = " + sum);
    }
}
