import java.util.Scanner;

public class Array12_AverageOfPositiveNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int sum = 0;
        int count = 0;

        for (int i = 0; i < size; i++) {
            System.out.print("Enter an element: ");
            int number = input.nextInt();
            if (number > 0) {
                sum = sum + number;
                count++;
            }
        }

        if (count > 0) {
            System.out.println("Average = " + (double) sum / count);
        } else {
            System.out.println("There are no positive numbers");
        }
    }
}
