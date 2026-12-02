import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Array23_AlternatePositiveNegative {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        List<Integer> positive = new ArrayList<>();
        List<Integer> negative = new ArrayList<>();
        List<Integer> zero = new ArrayList<>();
        System.out.print("Enter array elements: ");
        for (int i = 0; i < size; i++) {
            int value = input.nextInt();
            if (value > 0) positive.add(value);
            else if (value < 0) negative.add(value);
            else zero.add(value);
        }
        List<Integer> result = new ArrayList<>();
        int p = 0, n = 0;
        boolean usePositive = positive.size() >= negative.size();
        while (p < positive.size() && n < negative.size()) {
            if (usePositive) {
                result.add(positive.get(p++));
                result.add(negative.get(n++));
            } else {
                result.add(negative.get(n++));
                result.add(positive.get(p++));
            }
        }
        while (p < positive.size()) result.add(positive.get(p++));
        while (n < negative.size()) result.add(negative.get(n++));
        result.addAll(zero);
        System.out.println("Alternating array (remaining values and zeros follow): " + result);
    }
}
