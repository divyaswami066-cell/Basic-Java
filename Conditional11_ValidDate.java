import java.util.Scanner;

public class Conditional11_ValidDate {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter day, month, and year: ");
        int day = input.nextInt();
        int month = input.nextInt();
        int year = input.nextInt();
        boolean leap = year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
        int[] daysInMonth = {31, leap ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        boolean valid = year > 0 && month >= 1 && month <= 12
                && day >= 1 && day <= daysInMonth[Math.max(0, Math.min(11, month - 1))];
        System.out.println(valid ? "Valid date" : "Invalid date");
    }
}
