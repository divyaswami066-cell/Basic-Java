public class Number17_ArmstrongNumbersTo1000 {
    public static void main(String[] args) {
        for (int number = 1; number <= 1000; number++) {
            int digits = 0;
            int temp = number;
            while (temp > 0) {
                digits++;
                temp = temp / 10;
            }

            int sum = 0;
            temp = number;
            while (temp > 0) {
                int digit = temp % 10;
                int power = 1;
                for (int i = 1; i <= digits; i++) {
                    power = power * digit;
                }
                sum = sum + power;
                temp = temp / 10;
            }

            if (sum == number) {
                System.out.println(number);
            }
        }
    }
}
