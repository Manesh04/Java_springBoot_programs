package Infosys;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SecondHighest {

    public static void main(String[] args) {

//        List<Integer> numbers = Arrays.asList(10, 20, 30, 70, 50);
//
//        //Sort in Descending order, remove duplicates, pick second element
//        int secondHighest = numbers.stream()
//                .distinct()   //remove duplicates
//                .sorted(Comparator.reverseOrder()) // sort descending
//                .skip(1) //skip the first(highest)
//                .findFirst() //get the next one
//                .orElseThrow(()-> new RuntimeException("No Second Highest"));
//
//        System.out.println("Second Highest: "+secondHighest);

    List<Integer> numbers = Arrays.asList(10,20,20,30,50,100,60,10);

    int secondHighest = numbers.stream()
            .distinct() //remove duplicates
            .sorted(Comparator.reverseOrder()) //sort descending
            .skip(1) //skip the first (highest)
            .findFirst()
            .orElseThrow(()-> new RuntimeException("No Second Highest"));

        System.out.println("Second Highest: "+secondHighest);

    }
}
