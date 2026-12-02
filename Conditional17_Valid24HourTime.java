import java.util.Scanner;

public class Conditional17_Valid24HourTime {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter hour and minute: ");
        int hour = input.nextInt();
        int minute = input.nextInt();
        boolean valid = hour >= 0 && hour <= 23 && minute >= 0 && minute <= 59;
        System.out.println(valid ? "Valid time" : "Invalid time");
    }
}
