import java.util.Scanner;

public class Array29_MaximumSubarraySum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        if (size <= 0) {
            System.out.println("Array must contain at least one element.");
            return;
        }
        System.out.print("Enter array elements: ");
        long current = input.nextLong();
        long maximum = current;
        for (int i = 1; i < size; i++) {
            long value = input.nextLong();
            current = Math.max(value, current + value);
            maximum = Math.max(maximum, current);
        }
        System.out.println("Maximum contiguous subarray sum = " + maximum);
    }
}
