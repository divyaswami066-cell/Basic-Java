import java.util.Scanner;

public class Array26_MajorityElement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int[] values = new int[size];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < size; i++) values[i] = input.nextInt();
        int candidate = 0, count = 0;
        for (int value : values) {
            if (count == 0) candidate = value;
            count += value == candidate ? 1 : -1;
        }
        count = 0;
        for (int value : values) if (value == candidate) count++;
        if (count > size / 2) System.out.println("Majority element = " + candidate);
        else System.out.println("No majority element");
    }
}
