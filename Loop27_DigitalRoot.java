import java.util.Scanner;

public class Loop27_DigitalRoot {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        long number = input.nextLong();
        while (number <= -10 || number >= 10) {
            long sum = 0;
            while (number != 0) {
                sum += Math.abs(number % 10);
                number /= 10;
            }
            number = sum;
        }
        System.out.println("Digital root = " + Math.abs(number));
    }
}
