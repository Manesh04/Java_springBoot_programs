package DSA.practice;

public class ReverseArray_P1 {

    public static void main(String[] args) {

        int [] arr={1,2,3,4,5};

        int first =0;
        int end = arr.length-1;

       while (first<end){
           int temp = arr[first];
           arr[first]=arr[end];
           arr[end]=temp;

           first++;
           end--;
       }

       for (int num : arr){
           System.out.print(num+" ");

       }
    }
}
