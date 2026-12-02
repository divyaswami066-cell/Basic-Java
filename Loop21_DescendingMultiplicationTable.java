import java.util.Scanner;

public class Loop21_DescendingMultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        for (int i = 10; i >= 1; i--)
            System.out.println(number + " x " + i + " = " + (number * i));
    }
}
