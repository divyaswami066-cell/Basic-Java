import java.util.Scanner;
public class Array10_RemoveDuplicates {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }
        int[] unique = new int[10];
        int size = 0;
        for (int i = 0; i < arr.length; i++) {
            boolean exists = false;
            for (int j = 0; j < size; j++)
                if (unique[j] == arr[i]) exists = true;
            if (!exists) unique[size++] = arr[i];
        }
        System.out.print("After removing duplicates: ");
        for (int i = 0; i < size; i++) System.out.print(unique[i] + " ");
    }
}
