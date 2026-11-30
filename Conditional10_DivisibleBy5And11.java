import java.util.Scanner;
public class Conditional10_DivisibleBy5And11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        if (number % 5 == 0 && number % 11 == 0)
            System.out.println("Divisible by both 5 and 11");
        else System.out.println("Not divisible by both 5 and 11");
    }
}
