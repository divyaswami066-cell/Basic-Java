import java.util.Scanner;
public class Array06_SearchElement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }
        System.out.print("Enter element to search: ");
        int key = input.nextInt();
        boolean found = false;
        for (int i = 0; i < arr.length; i++)
            if (arr[i] == key) found = true;
        if (found) System.out.println("Element found");
        else System.out.println("Element not found");
    }
}
