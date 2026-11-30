import java.util.Scanner;
public class Conditional08_PassOrFail {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter marks: ");
        int marks = input.nextInt();
        if (marks >= 35) System.out.println("Passed");
        else System.out.println("Failed");
    }
}
