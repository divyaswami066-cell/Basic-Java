import java.util.Scanner;

class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter years of experience: ");
        int years = sc.nextInt();

        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();

        if (years < 0 || salary < 0) {
            System.out.println("Invalid input");
        } else {
            double bonus;

            if (years < 2) {
                bonus = salary * 5 / 100;
            } else if (years <= 5) {
                bonus = salary * 10 / 100;
            } else {
                bonus = salary * 15 / 100;
            }

            System.out.println("Bonus = Rs. " + bonus);
        }
    }
}