import java.util.Scanner;

public class Array17_DuplicateElements {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter an element: ");
            numbers[i] = input.nextInt();
        }

        System.out.print("Duplicate elements: ");
        boolean found = false;
        for (int i = 0; i < size; i++) {
            boolean alreadyPrinted = false;
            for (int previous = 0; previous < i; previous++) {
                if (numbers[previous] == numbers[i]) {
                    alreadyPrinted = true;
                    break;
                }
            }
            if (!alreadyPrinted) {
                for (int j = i + 1; j < size; j++) {
                    if (numbers[i] == numbers[j]) {
                        System.out.print(numbers[i] + " ");
                        found = true;
                        break;
                    }
                }
            }
        }
        if (!found) {
            System.out.print("none");
        }
        System.out.println();
    }
}
