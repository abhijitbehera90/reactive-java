package com.com.algo;

import java.util.*;

public class PairSumSortedlistOutput {
    public static List<List<Integer>> twoSumSorted(int[] nums, int target) {
        Set<Integer> seen = new HashSet<>();
        Set<List<Integer>> result = new HashSet<>();

        for (int num : nums) {
            int complement = target - num;
            if (seen.contains(complement)) {
                List<Integer> pair = Arrays.asList(Math.min(num, complement), Math.max(num, complement));
                result.add(pair); // Set ensures uniqueness
            }
            seen.add(num);
        }

        List<List<Integer>> sortedResult = new ArrayList<>(result);
        sortedResult.sort(Comparator.comparingInt((List<Integer> l) -> l.get(0))
                                    .thenComparingInt(l -> l.get(1)));
        return sortedResult;
    }

    public static void main(String[] args) {
        int[] input = {3, 1, 5, 7};
        int target = 8;
        System.out.println(twoSumSorted(input, target)); // Output: [[1, 7], [3, 5]]
    }
}
