package NewgenSoftware.arrayExamples;

import java.util.HashSet;

public class FindDuplicates {

    public static void main(String[] args) {

        int[] arr = {1, 1, 1, 2, 3, 4, 5, 6};

        boolean isDuplicate = false;
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            if (!set.add(num)) {
                System.out.println("Duplicate Numbers: " + num);
                isDuplicate = true;
            }
        }

        if (!isDuplicate) {
            System.out.println("No Duplicate Numbers");
        }
    }
}
