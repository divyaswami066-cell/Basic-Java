import java.util.Scanner;

public class Number28_CircularPrime {
    private static boolean isPrime(long number) {
        if (number < 2) return false;
        for (long divisor = 2; divisor <= number / divisor; divisor++)
            if (number % divisor == 0) return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        long number = input.nextLong();
        if (number < 0) {
            System.out.println("Not a circular prime");
            return;
        }
        long place = 1;
        int rotations = 0;
        for (long value = number; value >= 10; value /= 10) {
            place *= 10;
            rotations++;
        }
        long rotation = number;
        boolean circular = true;
        for (int i = 0; i <= rotations; i++) {
            if (!isPrime(rotation)) {
                circular = false;
                break;
            }
            rotation = (rotation % 10) * place + rotation / 10;
        }
        System.out.println(circular ? "Circular prime" : "Not a circular prime");
    }
}
