package babbar_DSA_Series.patterns;

public class SolidSquarePattern {

    public static void main(String[] args) {

//        int n = 8;
//
//        for (int row = 1; row <= n; row++) {
////            For each row -> n columns
//            for (int col = 1; col <= n; col++) {
////                Print stars
//                System.out.print("* ");
//            }
////            Move to next line or row
//            System.out.println();
//        }

//        example.2 SOLID RECTANGLE PATTERN

        int n = 3;

        for (int row = 1; row <= n; row++){
            //For each row -> 5 column
            for (int col = 1; col <= 5; col++){
                System.out.print("* ");
            }
            System.out.println();
        }


    }
}
