package NewgenSoftware.arrayPractice;

import java.util.HashSet;

public class FindDuplicates_1 {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 1, 6};
        boolean isDuplicate = false;
        HashSet<Integer> set = new HashSet<>();


        for (int num: arr){
            if (!set.add(num)){
                System.out.println("Duplicate Numbers: "+num);
                isDuplicate = true;
            }
        }

        if (!isDuplicate){
            System.out.println("No Duplicate Found");
        }
    }
}
