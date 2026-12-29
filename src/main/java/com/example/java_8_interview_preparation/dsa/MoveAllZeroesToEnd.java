package com.example.java_8_interview_preparation.dsa;

import java.util.Arrays;

public class MoveAllZeroesToEnd {
    private static int[] moveAllZeroesToRight(int[] arr) {
        int zeroCount = 0;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[zeroCount] = arr[i];
                zeroCount++;
            }
        }

        for (int i = zeroCount; i < n; i++) {
            arr[i] = 0;
        }
        return arr;

    }

    private static int[] optimizeMoveAllZeroesToRight(int[] arr) {
        int slow = 0;
        for (int fast = 0; fast < arr.length - 1; fast++) {
            if (arr[fast] != 0) {

                if (slow != fast) {
                    int temp = arr[slow];
                    arr[slow] = arr[fast];
                    arr[fast] = temp;
                }
                slow++;
            }
        }
        return arr;
    }


    public static void main(String[] args) {
        int[] arr = {1, 2, 0, 4, 0, 5, 0, 6};

        System.out.println(Arrays.toString(moveAllZeroesToRight(arr)));
        System.out.println(Arrays.toString(optimizeMoveAllZeroesToRight(arr)));
    }
}
