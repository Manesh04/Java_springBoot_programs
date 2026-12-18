package DSA;

import java.util.HashSet;

public class FindDuplicates {

    public static void main(String[] args) {

        int [] arr={1,2,3,4,5,1,4,3};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();

        for (int num : arr){
            if (!seen.add(num)){
                duplicate.add(num);
            }
        }

        System.out.print("Duplicate elements: "+duplicate);

    }
}
