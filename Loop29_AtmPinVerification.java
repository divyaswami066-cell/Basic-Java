import java.util.Scanner;

public class Loop29_AtmPinVerification {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int correctPin = 1234;
        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Enter PIN: ");
            if (input.nextInt() == correctPin) {
                System.out.println("PIN accepted.");
                return;
            }
            System.out.println("Incorrect PIN. Attempts remaining: " + (3 - attempt));
        }
        System.out.println("Card blocked after three failed attempts.");
    }
}
