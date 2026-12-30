package babbar_DSA_Series.patterns;

public class SolidPyramidPattern {

    public static void main(String[] args) {

        int n = 5;

        for (int row = 1; row <= n; row++) {
//            for each row -> variable column
            //spaces
            for (int col = 1; col <= n - row; col++) {
                System.out.print("  ");
            }
//            stars
            for (int col = 1; col <= 2 * row - 1; col++) {
                System.out.print("* ");
            }
//            move to next line
            System.out.println();
        }
    }
}
