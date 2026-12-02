import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Array25_Leaders {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int[] values = new int[size];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < size; i++) values[i] = input.nextInt();
        List<Integer> leaders = new ArrayList<>();
        if (size > 0) {
            int maximum = values[size - 1];
            leaders.add(maximum);
            for (int i = size - 2; i >= 0; i--) {
                if (values[i] > maximum) {
                    maximum = values[i];
                    leaders.add(maximum);
                }
            }
        }
        System.out.print("Leaders: ");
        for (int i = leaders.size() - 1; i >= 0; i--) System.out.print(leaders.get(i) + " ");
        System.out.println();
    }
}
