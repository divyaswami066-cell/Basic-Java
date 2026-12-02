import java.util.Scanner;

public class Conditional18_TriangleByAngles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three angles in degrees: ");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();
        if (a <= 0 || b <= 0 || c <= 0 || (long) a + b + c != 180) {
            System.out.println("Angles do not form a valid triangle.");
        } else if (a == 90 || b == 90 || c == 90) {
            System.out.println("Valid right-angled triangle");
        } else if (a > 90 || b > 90 || c > 90) {
            System.out.println("Valid obtuse-angled triangle");
        } else {
            System.out.println("Valid acute-angled triangle");
        }
    }
}
