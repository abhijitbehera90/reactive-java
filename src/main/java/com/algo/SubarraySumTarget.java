package com.com.algo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SubarraySumTarget {
    public static List<int[]> findSubarrays(int[] nums, int target) {
        Map<Integer, List<Integer>> prefixMap = new HashMap<>();
        List<int[]> result = new ArrayList<>();
        int prefixSum = 0;

        prefixMap.put(0, new ArrayList<>(List.of(-1))); // base case

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];
            int complement = prefixSum - target;

            if (prefixMap.containsKey(complement)) {
                for (int startIdx : prefixMap.get(complement)) {
                    result.add(new int[] {startIdx + 1, i});
                }
            }

            prefixMap.computeIfAbsent(prefixSum, k -> new ArrayList<>()).add(i);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, -3, 4, 2, -1, 1};
        int target = 3;
        List<int[]> subarrays = findSubarrays(nums, target);

        System.out.println("Subarrays with sum " + target + ":");
        for (int[] subarray : subarrays) {
            System.out.println("Start: " + subarray[0] + ", End: " + subarray[1]);
        }
    }
}
