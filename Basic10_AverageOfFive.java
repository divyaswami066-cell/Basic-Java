import java.util.Scanner;
public class Basic10_AverageOfFive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double sum = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter number " + i + ": ");
            sum = sum + input.nextDouble();
        }
        System.out.println("Average = " + (sum / 5));
    }
}
