public class Pattern50_CenteredPyramid {
    public static void main(String[] args) {
        for (int row = 1; row <= 6; row++) {
            for (int column = 1; column <= row; column++)
                System.out.print((column % 2 == 1 ? "1" : "0"));
            System.out.println();
        }
    }
}
