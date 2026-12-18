package Webdirekt;

public class StarPattern {

    public static void main(String[] args) {

        int n = 7; // total rows

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if ((i == 0 && j == 3) ||                 // top
                        (i == 1 && (j == 2 || j == 4)) ||
                        (i == 2 && (j == 1 || j == 5)) ||
                        (i == 3 && (j == 0 || j == 3 || j == 6)) || // middle
                        (i == 4 && (j == 1 || j == 5)) ||
                        (i == 5 && (j == 2 || j == 4)) ||
                        (i == 6 && j == 3)) {                 // bottom

                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
