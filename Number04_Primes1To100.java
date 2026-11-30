public class Number04_Primes1To100 {
    public static void main(String[] args) {
        for (int number = 2; number <= 100; number++) {
            boolean prime = true;
            for (int i = 2; i < number; i++)
                if (number % i == 0) prime = false;
            if (prime) System.out.print(number + " ");
        }
    }
}
