package babbar_DSA_Series.patterns;

public class HollowRectangle {

    public static void main(String[] args) {

        int n =10;

        for (int row=1; row<=n;row++){

            for (int col=1; col<=6; col++){

                if(row==1||row==n){
                    System.out.print("* ");
                }else {
//                    middle rows
                    if(col==1 || col==6){
                        System.out.print("* ");
                    }else {
                        System.out.print("  ");
                    }
                }
            }
            System.out.println();
        }
    }
}
