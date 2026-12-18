package Infosys;

import java.util.*;
import java.util.stream.Collectors;

public class DuplicateWithStream {

    public static void main(String[] args) {

//        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6, 3);

//        Set<Integer> duplicates = numbers.stream()
//                .collect(Collectors.groupingBy(n -> n, Collectors.counting())) //count occurrence
//                .entrySet().stream()
//                .filter(e -> e.getValue() > 1) //keep only duplicates
//                .map(Map.Entry::getKey) //extract numbers
//                .collect(Collectors.toSet());
//
//        System.out.println("Duplicate Numbers: "+duplicates);

//        PR.1

//        Set<Integer> duplicates = numbers.stream()
//                .collect(Collectors.groupingBy(n -> n, Collectors.counting())) //count occurrence
//                .entrySet().stream()
//                .filter(e -> e.getValue() >1) //keep only duplicates
//                .map(Map.Entry ::getKey) //extract numbers
//                .collect(Collectors.toSet());
//
//        System.out.println("Duplicate Numbers: "+duplicates);

//        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6, 3);
//
//        Set<Integer> duplicates = numbers.stream()
//                .collect(Collectors.groupingBy(n -> n, Collectors.counting())) //Count Occurrence
//                .entrySet().stream()
//                .filter(e -> e.getValue()>1) // keep only duplicates
//                .map(Map.Entry::getKey) //extract numbers
//                .collect(Collectors.toSet());
//
//        System.out.println("Duplicate Numbers: "+duplicates);


//        2nd approach
//        List<Integer> list = Arrays.asList(1, 2, 3, 2, 4, 1);
//        Set<Integer> seen = new HashSet<>();
//
//        Set<Integer> duplicates = list.stream()
//                .filter(n -> !seen.add(n))
//                .collect(Collectors.toSet());
//
//        System.out.println("Duplicates Num : "+duplicates);

        List<Integer> list = Arrays.asList(1,2,3,4,2,3);
        HashSet<Integer> seen = new HashSet<>();

        Set<Integer> duplicates = list.stream()
                .filter(n -> !seen.add(n))
                .collect(Collectors.toSet());

        System.out.println("Duplicate Numbers : "+duplicates);
    }
}
