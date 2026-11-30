import java.util.Scanner;
public class Array07_ReverseArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }
        System.out.print("Reversed array: ");
        for (int i = arr.length - 1; i >= 0; i--) System.out.print(arr[i] + " ");
    }
}
