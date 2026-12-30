package babbar_DSA_Series.patterns;

public class SymmetricNumberPyramid {

    public static void main(String[] args) {

        int n = 4;

        for (int row = 1; row <= n; row++) {
            //part 1 spaces
            for (int col = 1; col <= n - row; col++) {
                System.out.print("  ");
            }

            //part 2 Numbers
            for (int col = 1; col <= row; col++) {
                System.out.print(col + " ");
            }

            //part 3
//            int rowValue = row;
            int decRowValue = row - 1;
            for (int col = 1; col <= row - 1; col++) {
                System.out.print(decRowValue + " ");
                decRowValue--;
            }

            System.out.println();
        }
    }
}
