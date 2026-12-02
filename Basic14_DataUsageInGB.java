import java.util.Scanner;

public class Basic14_DataUsageInGB {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter data used in MB and KB: ");
        double megabytes = input.nextDouble();
        double kilobytes = input.nextDouble();
        double gigabytes = (megabytes + kilobytes / 1024.0) / 1024.0;
        System.out.printf("Total data = %.6f GB%n", gigabytes);
    }
}
