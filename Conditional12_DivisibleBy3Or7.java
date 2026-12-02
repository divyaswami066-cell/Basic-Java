import java.util.Scanner;

public class Conditional12_DivisibleBy3Or7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = input.nextInt();
        boolean by3 = number % 3 == 0;
        boolean by7 = number % 7 == 0;
        if (by3 && by7) System.out.println("Divisible by both 3 and 7");
        else if (by3) System.out.println("Divisible by 3 only");
        else if (by7) System.out.println("Divisible by 7 only");
        else System.out.println("Divisible by neither 3 nor 7");
    }
}
