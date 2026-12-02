public class Pattern49_RepeatedNumberTriangle {
    public static void main(String[] args) {
        for (int row = 1; row <= 5; row++) {
            for (int i = 0; i < row - (row == 5 ? 1 : 0); i++) System.out.print("*");
            for (int i = 0; i < 2 * (5 - row) - 1; i++) System.out.print(" ");
            for (int i = 0; i < row; i++) System.out.print("*");
            System.out.println();
        }
    }
}
