import java.util.Scanner;

public class Array21_LongestIncreasingSequence {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        if (size <= 0) {
            System.out.println("Array must contain at least one element.");
            return;
        }
        int[] values = new int[size];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < size; i++) values[i] = input.nextInt();
        int bestStart = 0, bestLength = 1, start = 0, length = 1;
        for (int i = 1; i < size; i++) {
            if (values[i] > values[i - 1]) {
                length++;
            } else {
                start = i;
                length = 1;
            }
            if (length > bestLength) {
                bestStart = start;
                bestLength = length;
            }
        }
        System.out.print("Longest strictly increasing contiguous sequence: ");
        for (int i = bestStart; i < bestStart + bestLength; i++)
            System.out.print(values[i] + (i + 1 == bestStart + bestLength ? "\n" : " "));
    }
}
