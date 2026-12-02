import java.util.Arrays;
import java.util.Scanner;

public class Array28_EvenIndexSmaller {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int[] sorted = new int[size];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < size; i++) sorted[i] = input.nextInt();
        Arrays.sort(sorted);
        int[] values = new int[size];
        int evenCount = (size + 1) / 2;
        for (int i = 0; i < evenCount; i++) values[2 * i] = sorted[i];
        for (int i = 0; i < size / 2; i++) values[2 * i + 1] = sorted[evenCount + i];
        boolean possible = true;
        if (size > 1 && sorted[evenCount - 1] >= sorted[evenCount]) possible = false;
        if (possible) System.out.println("Rearranged array = " + Arrays.toString(values));
        else System.out.println("No strict even-index/odd-index arrangement is possible.");
    }
}
