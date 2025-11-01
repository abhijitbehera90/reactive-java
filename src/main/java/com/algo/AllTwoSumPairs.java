package com.com.algo;

import java.util.*;

public class AllTwoSumPairs {
    public static List<int[]> findAllPairs(int[] nums, int target) {
        List<int[]> result = new ArrayList<>();
        Map<Integer, Integer> freqMap = new HashMap<>();

        for (int num : nums) {
            int complement = target - num;
            if (freqMap.getOrDefault(complement, 0) > 0) {
                result.add(new int[] {complement, num});
                freqMap.put(complement, freqMap.get(complement) - 1); // avoid reuse
            } else {
                freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 5, 7, -1, 5,4,2,3,3};
        int target = 6;
        List<int[]> pairs = findAllPairs(nums, target);

        System.out.println("Pairs with sum " + target + ":");
        for (int[] pair : pairs) {
            System.out.println(Arrays.toString(pair));
        }
    }
}
