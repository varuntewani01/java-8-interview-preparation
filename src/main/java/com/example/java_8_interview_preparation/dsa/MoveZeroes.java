package com.example.java_8_interview_preparation.dsa;

import java.util.Arrays;

public class MoveZeroes {

    private static int[] moveZeroesToRight(int[] arr) {

        int resultCount = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[resultCount] = arr[i];
                resultCount++;
            }
        }

        for (int i = resultCount; i < arr.length; i++) {
            arr[i] = 0;
        }
        return arr;
    }


    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        //Expected o/p : {1, 3, 12, 0, 0}
        System.out.println(Arrays.toString(moveZeroesToRight(arr)));
    }
}
