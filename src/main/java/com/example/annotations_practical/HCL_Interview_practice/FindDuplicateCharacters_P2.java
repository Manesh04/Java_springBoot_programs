package com.example.annotations_practical.HCL_Interview_practice;

import java.util.HashMap;

public class FindDuplicateCharacters_P2 {

    public static void main(String[] args) {

        String str="programmingmmmmppp";

        HashMap<Character, Integer> charCount=new HashMap<>();

        for (char ch: str.toCharArray()){
            charCount.put(ch, charCount.getOrDefault(ch, 0)+1);
        }

        System.out.print("Duplicate elements: ");

        for (char ch : charCount.keySet()){
            if (charCount.get(ch)>1){
                System.out.print(ch+" ");
            }
        }
    }
}
