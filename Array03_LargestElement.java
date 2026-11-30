import java.util.Scanner;
public class Array03_LargestElement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }
        int largest = arr[0];
        for (int i = 1; i < arr.length; i++)
            if (arr[i] > largest) largest = arr[i];
        System.out.println("Largest = " + largest);
    }
}
