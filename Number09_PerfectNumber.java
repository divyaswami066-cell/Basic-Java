import java.util.Scanner;
public class Number09_PerfectNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt(), sum = 0;
        for (int i = 1; i < number; i++)
            if (number % i == 0) sum = sum + i;
        if (sum == number) System.out.println("Perfect Number");
        else System.out.println("Not a Perfect Number");
    }
}
