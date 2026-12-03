
import java.util.Scanner;

public class Q6s2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pin = 1234;
        int enteredPin;
        int attempts = 0;

        while (attempts < 3) {
            System.out.print("Enter PIN: ");
            enteredPin = sc.nextInt();
            attempts++;

            if (enteredPin == pin) {
                System.out.println("Access Granted");
                break;
            } else {
                if (attempts < 3) {
                    System.out.println("Remaining attempts: " + (3 - attempts));
                } else {
                    System.out.println("Account Temporarily Locked");
                }
            }
        }

        sc.close();
    }
}
