package com.com.algo;

import java.util.*;

public class TopKUsersExact {
    public static List<String> findTopKUsers(List<String> logStream, int K) {
        Map<String, Integer> freqMap = new HashMap<>();

        // Count hits per user
        for (String user : logStream) {
            freqMap.put(user, freqMap.getOrDefault(user, 0) + 1);
        }

        // Min-heap to track top K users
        PriorityQueue<Map.Entry<String, Integer>> minHeap =
            new PriorityQueue<>(Map.Entry.comparingByValue());

        for (Map.Entry<String, Integer> entry : freqMap.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > K) {
                minHeap.poll();
            }
        }

        // Extract top K users
        List<String> result = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            result.add(minHeap.poll().getKey());
        }
        Collections.reverse(result); // Optional: highest first
        return result;
    }

    public static void main(String[] args) {
        List<String> logs = Arrays.asList("alice", "bob", "alice", "carol", "bob", "bob", "dave", "alice");
        List<String> topK = findTopKUsers(logs, 2);
        System.out.println("Top K users: " + topK); // Output: [alice, bob]
    }
}
