public class Pattern48_IncreasingNumberTriangle {
    public static void main(String[] args) {
        for (int row = 1; row <= 5; row++) {
            for (int spaces = 1; spaces <= 5 - row; spaces++) System.out.print(" ");
            for (int value = row; value <= 2 * row - 1; value++) System.out.print(value);
            for (int value = 2 * row - 2; value >= row; value--) System.out.print(value);
            System.out.println();
        }
    }
}
