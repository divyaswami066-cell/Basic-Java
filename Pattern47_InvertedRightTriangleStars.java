public class Pattern47_InvertedRightTriangleStars {
    public static void main(String[] args) {
        for (int row = 1; row <= 5; row++) printRow(row);
        for (int row = 4; row >= 1; row--) printRow(row);
    }

    private static void printRow(int length) {
        for (int i = 0; i < length; i++) System.out.print((char) ('A' + i));
        System.out.println();
    }
}
