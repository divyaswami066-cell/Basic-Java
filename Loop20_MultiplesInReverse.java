import java.util.Scanner;

public class Loop20_MultiplesInReverse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number and N: ");
        int number = input.nextInt();
        int n = input.nextInt();

        for (int i = n; i >= 1; i--) {
            System.out.println(number * i);
        }
    }
}
