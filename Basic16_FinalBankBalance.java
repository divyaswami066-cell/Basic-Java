import java.util.Scanner;

public class Basic16_FinalBankBalance {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter principal, annual interest rate (%), and years: ");
        double principal = input.nextDouble();
        double rate = input.nextDouble();
        double years = input.nextDouble();
        double finalBalance = principal + principal * rate * years / 100.0;
        System.out.printf("Final balance = %.2f%n", finalBalance);
    }
}
