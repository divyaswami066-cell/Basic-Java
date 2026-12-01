import java.util.Scanner;

public class Array13_CountZeros {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int zeroCount = 0;

        for (int i = 0; i < size; i++) {
            System.out.print("Enter an element: ");
            if (input.nextInt() == 0) {
                zeroCount++;
            }
        }

        System.out.println("Number of zeros = " + zeroCount);
    }
}
