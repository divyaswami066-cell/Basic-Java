import java.util.Scanner;
public class Array02_SumOfElements {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[10];
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = input.nextInt();
            sum = sum + arr[i];
        }
        System.out.println("Sum = " + sum);
    }
}
