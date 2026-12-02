import java.util.Scanner;

public class Switch11_TrafficSignal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter signal color (RED, YELLOW, GREEN): ");
        String signal = input.next().toUpperCase();
        switch (signal) {
            case "RED": System.out.println("Stop"); break;
            case "YELLOW": System.out.println("Wait"); break;
            case "GREEN": System.out.println("Go"); break;
            default: System.out.println("Invalid signal color.");
        }
    }
}
