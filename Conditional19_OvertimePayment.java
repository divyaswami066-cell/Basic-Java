import java.util.Scanner;

public class Conditional19_OvertimePayment {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter hours worked: ");
        double hours = input.nextDouble();
        if (hours < 0) {
            System.out.println("Hours cannot be negative.");
            return;
        }
        double payment = Math.max(0, hours - 40) * 100;
        System.out.printf("Overtime payment (₹100/hour) = ₹%.2f%n", payment);
    }
}
