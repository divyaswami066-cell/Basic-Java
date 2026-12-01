import java.util.Scanner;

class ExamEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter attendance percentage: ");
        double attendance = sc.nextDouble();

        if (attendance < 0 || attendance > 100) {
            System.out.println("Invalid attendance");
        } else if (attendance >= 75) {
            System.out.println("Eligible for exam");
        } else {
            System.out.println("Not eligible for exam");
        }
    }
}