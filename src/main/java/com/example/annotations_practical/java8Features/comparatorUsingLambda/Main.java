package com.example.annotations_practical.java8Features.comparatorUsingLambda;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(6);
        list.add(2);
        list.add(10);
        list.add(1);
        list.add(3);
        list.add(100);

//        Using Comparator class implementation
        Collections.sort(list, new MyClass());

//        Using Lambda Expression
        Collections.sort(list, (a, b) -> b - a);
        System.out.println(list);
//====================================================================================================

        Set<Integer> set = new TreeSet<>();
        set.add(22);
        set.add(10);
        set.add(50);

        System.out.println("+------------BeforeSortingSet---------------|");
        System.out.println("Before manual sorting " + set);
        System.out.println("+------------BeforeSortingSet---------------|");

        System.out.println("==============================================");

        Set<Integer> afterSet = new TreeSet<>((a, b) -> b - a);
        afterSet.add(22);
        afterSet.add(10);
        afterSet.add(50);

        System.out.println("+------------AfterSortingSet------------------|");
        System.out.println("After manual sorting " + afterSet);
        System.out.println("+------------AfterSortingSet------------------|");

//====================================================================================================


        Map<Integer, String> map = new TreeMap<>();
        map.put(3, "m");
        map.put(1, "v");
        map.put(0, "a");

        System.out.println("|------------------------------------|");
        System.out.println("Before manual sorting " + map);
        System.out.println("|------------------------------------|");

        System.out.println("=================================================");

        Map<Integer, String> afterMap = new TreeMap<>((a, b) -> b - a);
        afterMap.put(3, "m");
        afterMap.put(1, "v");
        afterMap.put(0, "a");

        System.out.println("|------------------------------------|");
        System.out.println("After manual sorting " + afterMap);
        System.out.println("|------------------------------------|");

//===============================================================================================


        Student student1 = new Student(4, "Manish");
        Student student2 = new Student(1, "Vaibhav");
        Student student3 = new Student(5, "Akshay");

        List<Student> studentList = new ArrayList<Student>();
        studentList.add(student1);
        studentList.add(student2);
        studentList.add(student3);

        Collections.sort(studentList, (a,b)->a.id - b.id);
        System.out.println(studentList);

    }
}
