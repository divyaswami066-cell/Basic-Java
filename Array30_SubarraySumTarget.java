import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Array30_SubarraySumTarget {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int[] values = new int[size];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < size; i++) values[i] = input.nextInt();
        System.out.print("Enter target sum: ");
        long target = input.nextLong();
        Map<Long, Integer> earliestIndex = new HashMap<>();
        earliestIndex.put(0L, -1);
        long prefix = 0;
        int bestStart = -1;
        int bestEnd = -1;
        for (int i = 0; i < size; i++) {
            prefix += values[i];
            Integer before = earliestIndex.get(prefix - target);
            if (before != null && i - before > bestEnd - bestStart) {
                bestStart = before + 1;
                bestEnd = i;
            }
            earliestIndex.putIfAbsent(prefix, i);
        }
        if (bestStart == -1) System.out.println("No subarray has the target sum.");
        else System.out.println("Longest matching subarray (0-based inclusive): "
                + bestStart + " to " + bestEnd);
    }
}
