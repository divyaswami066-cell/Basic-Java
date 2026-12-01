import java.util.Scanner;

public class Array19_CommonElements {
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

        System.out.print("Common elements: ");
        boolean found = false;
        for (int i = 0; i < firstSize; i++) {
            boolean alreadyPrinted = false;
            for (int previous = 0; previous < i; previous++) {
                if (first[previous] == first[i]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            for (int j = 0; j < secondSize && !alreadyPrinted; j++) {
                if (first[i] == second[j]) {
                    System.out.print(first[i] + " ");
                    found = true;
                    break;
                }
            }
        }
        if (!found) {
            System.out.print("none");
        }
        System.out.println();
    }
}
