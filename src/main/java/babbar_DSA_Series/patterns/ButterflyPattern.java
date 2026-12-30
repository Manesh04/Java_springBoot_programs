package babbar_DSA_Series.patterns;

public class ButterflyPattern {

    public static void main(String[] args) {

        int n = 4;

        for (int row = 1; row <= n; row++) {
            //part1
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            //part2
            //spaces
            for (int col = 1; col <= 2 * (n - row); col++) {
                System.out.print("  ");
            }
            //part3
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        //Inverted symmetrical half

        for (int row = 1; row <= n; row++) {

            //part 4 stars
            for (int col = 1; col <= (n - row) + 1; col++) {
                System.out.print("* ");
            }

            //part 5 spaces
            for (int col=1; col<=2*row-2; col++){
                System.out.print("  ");
            }

            //part 6 stars
            for (int col = 1; col <= (n - row) + 1; col++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
