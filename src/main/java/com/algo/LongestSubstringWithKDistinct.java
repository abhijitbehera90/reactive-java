package com.com.algo;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithKDistinct {
    public static String longestSubstringWithKDistinct(String s, int k) {
        if (s == null || k == 0) return "";

        Map<Character, Integer> freqMap = new HashMap<>();
        int left = 0, maxLen = 0, start = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);

            while (freqMap.size() > k) {
                char leftChar = s.charAt(left);
                freqMap.put(leftChar, freqMap.get(leftChar) - 1);
                if (freqMap.get(leftChar) == 0) {
                    freqMap.remove(leftChar);
                }
                left++;
            }

            if (right - left + 1 > maxLen) {
                maxLen = right - left + 1;
                start = left;
            }
        }

        return s.substring(start, start + maxLen);
    }

    public static void main(String[] args) {
        String input = "eceba";
        int k = 2;
        System.out.println(longestSubstringWithKDistinct(input, k)); // Output: "ece"
    }
}