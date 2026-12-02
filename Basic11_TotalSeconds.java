import java.util.Scanner;

public class Basic11_TotalSeconds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter days, hours, and minutes: ");
        long days = input.nextLong();
        long hours = input.nextLong();
        long minutes = input.nextLong();
        long seconds = days * 86400 + hours * 3600 + minutes * 60;
        System.out.println("Total seconds = " + seconds);
    }
}
