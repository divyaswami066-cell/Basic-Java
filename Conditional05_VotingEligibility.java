import java.util.Scanner;
public class Conditional05_VotingEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = input.nextInt();
        if (age >= 18) System.out.println("Eligible to vote");
        else System.out.println("Not eligible to vote");
    }
}
