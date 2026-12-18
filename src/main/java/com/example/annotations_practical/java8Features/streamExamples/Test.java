package com.example.annotations_practical.java8Features.streamExamples;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {

    public static void main(String[] args) {

//        NORMAL EXAMPLE
        int[] arr = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                sum += arr[i];
            }
        }
        System.out.println(sum);


//    CONVERT IN STREAM

        int arr1[] = {1, 2, 3, 4, 5};
        int sum1 = Arrays.stream(arr1).filter(n -> n % 2 == 0).sum();
        System.out.println("Convert in stream:: " + sum1);


//        Types of conversion on stream

        List<String> list = Arrays.asList("abc", "pqr", "stu");
        Stream<String> myStream = list.stream();

        String[] array = {"Manish", "ashok", "thokale"};
        Stream<String> stream = Arrays.stream(array);

        Stream<Integer> integerStream = Stream.of(1, 2, 3);
        Stream<Integer> limit = Stream.iterate(0, n -> n + 1).limit(100);

        Stream<Integer> limit1 = Stream.generate(() -> (int) Math.random() * 100).limit(5);

    }
}
