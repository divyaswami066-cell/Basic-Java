import java.util.Scanner;

public class Array27_SmallestMissingPositive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int[] values = new int[size];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < size; i++) values[i] = input.nextInt();
        for (int i = 0; i < size; i++) {
            while (values[i] >= 1 && values[i] <= size
                    && values[values[i] - 1] != values[i]) {
                int target = values[i] - 1;
                int temporary = values[i];
                values[i] = values[target];
                values[target] = temporary;
            }
        }
        int missing = 1;
        while (missing <= size && values[missing - 1] == missing) missing++;
        System.out.println("Smallest missing positive integer = " + missing);
    }
}
