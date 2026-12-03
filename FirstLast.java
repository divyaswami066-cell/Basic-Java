
import java.util.*;
public class FirstLast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int a = sc.nextInt();
        a=Math.abs(a);
        int Lastdigit=a%10;
        int Firstdigit=a;
        while(Firstdigit>=10){
            Firstdigit=Firstdigit/10;
        }
        System.out.println("The first digit is :"+Firstdigit);
        System.out.println("The last digit is :"+Lastdigit);



    }    
}