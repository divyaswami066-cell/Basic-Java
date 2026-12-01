import java.util.Scanner;
public class Types {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int a = sc.nextInt();
        System.out.println("Enter second integer: ");
        int b = sc.nextInt();
        System.out.println("Enter a third integer: ");
        int c = sc.nextInt();
        if(a<=0||b<=0||c<=0 || a+b<c || a+c<b || b+c<a){
            System.out.println("Invalid triangle");
        }
        else if(a==b && b==c){
            System.out.println("Valid equilateral triangle");
        }
        else if(a==b || b==c || a==c){
            System.out.println("Valid isosceles triangle");
        }
        else{
            System.out.println("Valid scalene triangle");
        }

        sc.close();
    }
    
}
