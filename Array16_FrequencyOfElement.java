import java.util.Scanner;

public class Array16_FrequencyOfElement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter an element: ");
            numbers[i] = input.nextInt();
        }

        System.out.print("Enter the element to count: ");
        int wanted = input.nextInt();
        int count = 0;
        for (int number : numbers) {
            if (number == wanted) {
                count++;
            }
        }

        System.out.println("Frequency = " + count);
    }
}
