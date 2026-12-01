import java.util.Scanner;
public class Percentage {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter s1 marks: ");
        double s1 = sc.nextDouble();
        System.out.println("Enter s2 marks: ");
        double s2 = sc.nextDouble();
        System.out.println("Enter s3 marks: ");
        double s3 = sc.nextDouble();
        System.out.println("Enter s4 marks: ");
        double s4 = sc.nextDouble();
        System.out.println("Enter s5 marks: ");
        double s5 = sc.nextDouble();
        double total = s1 + s2 + s3 + s4 + s5;
        double percentage = total/5.0;
        System.out.println("Total marks: " + total);
        System.out.println("Percentage: " + percentage);
        sc.close();
    }
    
}
