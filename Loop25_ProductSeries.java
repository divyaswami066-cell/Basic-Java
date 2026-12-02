import java.util.Scanner;

public class Loop25_ProductSeries {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int terms = input.nextInt();
        for (int i = 1; i <= terms; i++) {
            long term = (long) i * (i + 1);
            System.out.print(term + (i == terms ? "\n" : ", "));
        }
        if (terms <= 0) System.out.println();
    }
}
