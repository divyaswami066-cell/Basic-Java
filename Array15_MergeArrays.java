import java.util.Scanner;

public class Array15_MergeArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first array size: ");
        int firstSize = input.nextInt();
        int[] first = new int[firstSize];
        for (int i = 0; i < firstSize; i++) {
            System.out.print("Enter an element: ");
            first[i] = input.nextInt();
        }

        System.out.print("Enter second array size: ");
        int secondSize = input.nextInt();
        int[] second = new int[secondSize];
        for (int i = 0; i < secondSize; i++) {
            System.out.print("Enter an element: ");
            second[i] = input.nextInt();
        }

        int[] merged = new int[firstSize + secondSize];
        for (int i = 0; i < firstSize; i++) {
            merged[i] = first[i];
        }
        for (int i = 0; i < secondSize; i++) {
            merged[firstSize + i] = second[i];
        }

        System.out.print("Merged array: ");
        for (int number : merged) {
            System.out.print(number + " ");
        }
        System.out.println();
    }
}
