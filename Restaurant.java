
import java.util.Scanner;

public class Restaurant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total bill: ");
        double bill = sc.nextDouble();

        System.out.print("Enter number of people: ");
        int people = sc.nextInt();

        if (people > 0) {
            System.out.printf("Each person pays: Rs. %.2f%n",
                    bill / people);
        } else {
            System.out.println("Number of people must be positive.");
        }

        sc.close();
    }
}
