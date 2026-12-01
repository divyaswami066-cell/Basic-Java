public class Pattern49_PalindromeNumberPyramid {
    public static void main(String[] args) {
        for (int row = 1; row <= 5; row++) {
            for (int space = 1; space <= 5 - row; space++) {
                System.out.print(" ");
            }
            for (int number = 1; number <= row; number++) {
                System.out.print(number);
            }
            for (int number = row - 1; number >= 1; number--) {
                System.out.print(number);
            }
            System.out.println();
        }
    }
}
