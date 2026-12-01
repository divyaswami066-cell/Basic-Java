import java.util.Scanner;
public class Hours {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter minutes: ");
        int minutes = sc.nextInt();
        int hours = minutes / 60;
        int remainingMinutes = minutes % 60;
        System.out.println("Hours: " + hours);
        System.out.println("Minutes: " + remainingMinutes);
        sc.close();
    }
    
}
