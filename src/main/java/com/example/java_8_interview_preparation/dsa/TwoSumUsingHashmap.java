package com.example.java_8_interview_preparation.dsa;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSumUsingHashmap {

    public static int[] getIndicesOfTwoNoEqualToSum(int[] arr, int target) {
        int[] result = new int[2];
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];
            if (map.containsKey(complement)) {
                result[0] = map.get(complement);
                result[1] = i;

                return result;
            }
            map.put(arr[i], i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        System.out.println(Arrays.toString(getIndicesOfTwoNoEqualToSum(nums, target)));
    }

}
