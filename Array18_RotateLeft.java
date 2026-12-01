import java.util.Scanner;

public class Array18_RotateLeft {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter an element: ");
            numbers[i] = input.nextInt();
        }

        if (size > 0) {
            int first = numbers[0];
            for (int i = 0; i < size - 1; i++) {
                numbers[i] = numbers[i + 1];
            }
            numbers[size - 1] = first;
        }

        System.out.print("Rotated array: ");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();
    }
}
