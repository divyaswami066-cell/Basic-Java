import java.util.Scanner;
public class GrossSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter basic salary: ");
        double basicsalary=sc.nextDouble();
        System.out.print("Enter HRA percentage: ");
        double hra=sc.nextDouble();
        System.out.print("Enter DA percentage: ");
        double da=sc.nextDouble();
        Double grosssalary=basicsalary+hra+da;
        System.out.println("Gross Salary: "+grosssalary);
        sc.close();
    }
    
}
