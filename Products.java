import java.util.Scanner;
public class Products {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter quantity: ");
        int q1 = sc.nextInt();
        System.out.print("Enter price per unit: ");
        int p1 = sc.nextInt();
        int product = q1 * p1;
        System.out.println("Total cost: " + product);
        sc.close();
    }
}
