import java.util.Scanner;

public class Basic15_AttendancePercentage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter classes attended and conducted: ");
        int attended = input.nextInt();
        int conducted = input.nextInt();
        if (conducted <= 0 || attended < 0 || attended > conducted) {
            System.out.println("Invalid class counts.");
            return;
        }
        System.out.printf("Attendance = %.2f%%%n", attended * 100.0 / conducted);
    }
}
