
import java.util.Scanner;

public class Q1s2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double p = sc.nextDouble();

        System.out.print("Enter annual rate (%): ");
        double r = sc.nextDouble();

        System.out.print("Enter time in years: ");
        double t = sc.nextDouble();

        double interest = (p * r * t) / 100;
        double total = p + interest;

        System.out.println("Simple Interest = " + interest);
        System.out.println("Total Repayment = " + total);

        sc.close();
    }
}
