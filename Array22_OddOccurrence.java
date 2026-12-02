import java.util.Scanner;

public class Array22_OddOccurrence {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int result = 0;
        System.out.print("Enter array elements: ");
        for (int i = 0; i < size; i++) result ^= input.nextInt();
        System.out.println("Element occurring an odd number of times = " + result);
    }
}
