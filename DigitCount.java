import java.util.Scanner;

class DigitCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        long num = Math.abs((long) n);

        if (num >= 10 && num <= 99) {
            System.out.println("Two-digit number");
        } else if (num >= 100 && num <= 999) {
            System.out.println("Three-digit number");
        } else if (num >= 1000) {
            System.out.println("More than three-digit number");
        } else {
            System.out.println("One-digit number");
        }
    }
}