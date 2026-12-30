package babbar_DSA_Series.patterns;

public class HollowPyramid {

    public static void main(String[] args) {

        int n =5;

        //spaces
        for(int row =1; row<=n; row++) {

            //part 1
            for (int col=1; col<=n-row; col++){
                System.out.print("  ");
            }
            //part2
            if (row == 1 || row == n){
                for (int col=1; col<=2*row-1; col++) {
                    System.out.print("* ");
                }
            }else {
                //middle rows
                //1*
                System.out.print("* ");
                //spaces 2r-3
                for (int col=1; col<= 2*row-3; col++){
                    System.out.print("  ");
                }
                //1*
                System.out.print("* ");
            }
            //move to next line
            System.out.println();
        }

    }
}
