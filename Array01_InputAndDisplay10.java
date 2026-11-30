import java.util.Scanner;
public class Array01_InputAndDisplay10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }
        System.out.print("Array elements: ");
        for (int i = 0; i < 10; i++) System.out.print(arr[i] + " ");
    }
}
