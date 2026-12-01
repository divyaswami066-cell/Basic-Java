public class Pattern47_AlphabetTriangle {
    public static void main(String[] args) {
        for (int row = 1; row <= 5; row++) {
            for (int column = 0; column < row; column++) {
                System.out.print((char) ('A' + column));
            }
            System.out.println();
        }
    }
}
