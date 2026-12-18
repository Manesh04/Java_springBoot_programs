package DSA.practice;

public class MaxInArray_P3 {

    public static void main(String[] args) {

        int[]arr= {1,2,3,4,5,10,6,15,7};

        int max=0;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i]>max){
                max = arr[i];
            }
        }

        System.out.println("Maximum Element: "+max);
    }
}
