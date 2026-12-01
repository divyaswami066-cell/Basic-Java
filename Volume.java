import java.util.Scanner;
public class Volume{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter side of the cube: ");
        double side = sc.nextDouble();
        double volume = side * side * side;
        System.out.println("Volume: " + volume);
        sc.close();
    }
    
}

