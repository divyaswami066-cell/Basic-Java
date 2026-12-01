public class Pattern48_InvertedNumberTriangle {
    public static void main(String[] args) {
        for (int row = 5; row >= 1; row--) {
            for (int number = row; number >= 1; number--) {
                System.out.print(number);
            }
            System.out.println();
        }
    }
}
