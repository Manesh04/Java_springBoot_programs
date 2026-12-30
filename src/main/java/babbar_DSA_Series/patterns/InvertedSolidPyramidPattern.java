package babbar_DSA_Series.patterns;

public class InvertedSolidPyramidPattern {

    public static void main(String[] args) {

        int n = 4;

        for (int row = 1; row <= n; row++) {
//            for each row -> variable column
//            spaces
            for (int col = 1; col <= row - 1; col++) {
                System.out.print("  ");
            }
//            stars
            for (int col = 1; col <= 2 * n - 2 * row + 1; col++) {
                System.out.print("* ");
            }

//            move to next line
            System.out.println();
        }
    }
}
