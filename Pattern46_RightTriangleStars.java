public class Pattern46_RightTriangleStars {
    public static void main(String[] args) {
        int value = 1;
        for (int row = 1; row <= 5; row++) {
            for (int column = 1; column <= row; column++) {
                System.out.print(value++ + (column == row ? "\n" : " "));
            }
        }
    }
}
