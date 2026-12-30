package babbar_DSA_Series;

import java.util.Scanner;

public class Java_Conditionals {

    public static void main(String[] args) {

//        1) if Statement

//        int dailyPractice = 12;
//
//        if (dailyPractice >= 10) {
//            System.out.println("Good consistency!");
//        }

//        2) if-else Statement

//        int score = 52;
//
//        if(score >= 50){
//            System.out.println("PASS");
//        }else {
//            System.out.println("FAIL");
//        }

//        3) if-else-if Ladder

//        int accuracy = 91;
//
//        if (accuracy >= 90) {
//            System.out.println("Excellent");
//        } else if (accuracy >= 75) {
//            System.out.println("Good");
//        } else if (accuracy >= 50) {
//            System.out.println("Average");
//        } else {
//            System.out.println("Needs Improvement");
//        }


//        4) Nested if-else
//        boolean hasSubscription = false;
//        int solvedProblem = 199;
//
//        if(hasSubscription){
//            if (solvedProblem >= 200){
//                System.out.println("Unlock Advance Sheet");
//            } else {
//                System.out.println("Practice More Problems");
//            }
//        }else {
//            System.out.println("Upgrade to Premium");
//        }

//        ========================================
//        5) Ternary Operator
//        ========================================

//        int streakDays = 35;
//
//        String status = (streakDays >= 30) ? "Consistent" : "Irregular";
//
//        System.out.println(status);


//        ======================================================
//        6) Switch Statement
//        ======================================================

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter Day Number");
//        int day = sc.nextInt();
//
//
//        switch (day) {
//            case 1:
//                System.out.println("Monday");
//                break;
//            case 2:
//                System.out.println("Tuesday");
//                break;
//            case 3:
//                System.out.println("Wednesday");
//                break;
//            case 4:
//                System.out.println("Thursday");
//                break;
//            case 5:
//                System.out.println("Friday");
//                break;
//            case 6:
//                System.out.println("Saturday");
//                break;
//            default:
//                System.out.println("Sunday");
//                break;
//        }

//        Input: number of problems solved
//Output:
//≥ 300 → Advanced
//≥ 150 → Intermediate
//else → Beginner

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Problem Solved Number");
        int solvedProblems = scanner.nextInt();

        if (solvedProblems >= 300){
            System.out.println("Advance");
        } else if (solvedProblems >= 150) {
            System.out.println("Intermediate");
        }else {
            System.out.println("Beginner");
        }


    }
}
