import java.util.Scanner;

public class Conditional14_ElectionEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = input.nextInt();
        if (age < 0) {
            System.out.println("Age cannot be negative.");
            return;
        }
        System.out.println(age >= 18 ? "Eligible to vote" : "Not eligible to vote");
        System.out.println(age >= 25 ? "Eligible to contest" : "Not eligible to contest");
    }
}
