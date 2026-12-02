import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter login hour: ");
        int lh = sc.nextInt();

        System.out.print("Enter login minute: ");
        int lm = sc.nextInt();

        System.out.print("Enter logout hour: ");
        int oh = sc.nextInt();

        System.out.print("Enter logout minute: ");
        int om = sc.nextInt();

        int login = lh * 60 + lm;
        int logout = oh * 60 + om;

        int total = logout - login;

        System.out.println("Working time: "
                + total / 60 + " hours "
                + total % 60 + " minutes");

        sc.close();
    }
}


