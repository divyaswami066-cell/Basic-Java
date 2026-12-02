import java.util.Scanner;

public class Switch12_StudentResultMenu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int total = 0;
        System.out.print("Enter marks in five subjects (0-100): ");
        for (int i = 0; i < 5; i++) total += input.nextInt();
        double average = total / 5.0;
        System.out.println("1. Total  2. Average  3. Grade");
        System.out.print("Choose an option: ");
        switch (input.nextInt()) {
            case 1: System.out.println("Total marks = " + total); break;
            case 2: System.out.printf("Average = %.2f%n", average); break;
            case 3:
                String grade = average >= 90 ? "A" : average >= 80 ? "B"
                        : average >= 70 ? "C" : average >= 60 ? "D"
                        : average >= 40 ? "E" : "F";
                System.out.println("Grade = " + grade);
                break;
            default: System.out.println("Invalid option.");
        }
    }
}
