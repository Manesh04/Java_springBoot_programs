package sarvatra_prepration;

import java.util.HashSet;

public class FindDuplicatesInArray {

    public static void main(String[] args) {
        int []arr = {1,2,3,4,5,1,2};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

      for (int num : arr){
          if (!seen.add(num)){
              duplicates.add(num);
          }
      }

        System.out.println("Duplicate elements: "+duplicates);
    }
}
