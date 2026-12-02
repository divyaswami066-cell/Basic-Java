public class Loop26_TwoDigitNumbersNoRepeatedDigits {
    public static void main(String[] args) {
        for (int tens = 1; tens <= 3; tens++)
            for (int units = 1; units <= 3; units++)
                if (tens != units) System.out.println(tens * 10 + units);
    }
}
