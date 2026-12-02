import java.util.Scanner;

public class Array24_EquilibriumIndex {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int[] values = new int[size];
        long total = 0;
        System.out.print("Enter array elements: ");
        for (int i = 0; i < size; i++) {
            values[i] = input.nextInt();
            total += values[i];
        }
        long left = 0;
        for (int i = 0; i < size; i++) {
            total -= values[i];
            if (left == total) {
                System.out.println("Equilibrium index (0-based) = " + i);
                return;
            }
            left += values[i];
        }
        System.out.println("No equilibrium index");
    }
}
