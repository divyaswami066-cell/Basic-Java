import java.util.Scanner;
public class Conditional09_Grade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter marks: ");
        int marks = input.nextInt();
        if (marks >= 90 && marks <= 100) System.out.println("Grade A");
        else if (marks >= 75) System.out.println("Grade B");
        else if (marks >= 60) System.out.println("Grade C");
        else if (marks >= 35) System.out.println("Grade D");
        else System.out.println("Fail");
    }
}
