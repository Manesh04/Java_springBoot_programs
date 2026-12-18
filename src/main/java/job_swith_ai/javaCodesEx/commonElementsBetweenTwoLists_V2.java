package job_swith_ai.javaCodesEx;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class commonElementsBetweenTwoLists_V2 {

    public static void main(String[] args) {

        List<Integer> list1 = Arrays.asList(1,2,3,4,5);
        List<Integer> list2 = Arrays.asList(4,5,6,7,8,9,1);

        Set<Integer> set = new HashSet<>(list1);

        set.retainAll(list2);

        System.out.println("Common Elements: "+set);
    }
}
