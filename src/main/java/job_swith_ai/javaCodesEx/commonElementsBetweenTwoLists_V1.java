package job_swith_ai.javaCodesEx;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class commonElementsBetweenTwoLists_V1 {

    public static void main(String[] args) {

        List<Integer> list1 = new ArrayList<>();
        list1.add(10);
        list1.add(20);
        list1.add(30);
        list1.add(40);


        List<Integer> list2 = new ArrayList<>();
        list2.add(30);
        list2.add(40);
        list2.add(50);
        list2.add(60);

        list1.retainAll(list2);

        System.out.println("Common Element: "+list1);


        //Using java 8

        List<Integer> common = list1.stream()
                .filter(list2::contains)
                .toList();

        System.out.println("Common Element get using Java8: "+common);
    }
}
