import java.util.Scanner;
public class Array04_SmallestElement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }
        int smallest = arr[0];
        for (int i = 1; i < arr.length; i++)
            if (arr[i] < smallest) smallest = arr[i];
        System.out.println("Smallest = " + smallest);
    }
}
