import java.util.Scanner;
public class Number03_Prime {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        boolean prime = number > 1;
        for (int i = 2; i < number && prime; i++)
            if (number % i == 0) prime = false;
        if (prime) System.out.println("Prime");
        else System.out.println("Not Prime");
    }
}
