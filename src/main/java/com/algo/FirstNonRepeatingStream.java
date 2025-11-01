package com.com.algo;

import java.util.*;

public class FirstNonRepeatingStream {
    public static List<Character> processStream(String stream) {
        Map<Character, Integer> freqMap = new HashMap<>();
        Queue<Character> queue = new LinkedList<>();
        List<Character> result = new ArrayList<>();

        for (char c : stream.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
            queue.offer(c);

            // Remove characters from the front that are now repeating
            while (!queue.isEmpty() && freqMap.get(queue.peek()) > 1) {
                queue.poll();
            }

            // Add current first non-repeating character or placeholder
            result.add(queue.isEmpty() ? '#' : queue.peek());
        }

        return result;
    }

    public static void main(String[] args) {
        String stream = "aabc";
        List<Character> output = processStream(stream);
        System.out.println(output); // Output: [a, a, b, b]
    }
}
