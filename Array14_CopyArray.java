import java.util.Scanner;

public class Array14_CopyArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int[] original = new int[size];
        int[] copy = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter an element: ");
            original[i] = input.nextInt();
            copy[i] = original[i];
        }

        System.out.print("Copied array: ");
        for (int i = 0; i < size; i++) {
            System.out.print(copy[i] + " ");
        }
        System.out.println();
    }
}
