import java.util.Scanner;
public class Number06_GCD {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = input.nextInt();
        System.out.print("Enter second number: ");
        int b = input.nextInt();
        while (b != 0) { int temp = b; b = a % b; a = temp; }
        System.out.println("GCD = " + a);
    }
}
