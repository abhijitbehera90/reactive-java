package com.com.ds;

import java.util.*;

public class MergeKSortedArrays {
    static class Pair {
        int value;
        int listIndex;
        int elementIndex;

        Pair(int value, int listIndex, int elementIndex) {
            this.value = value;
            this.listIndex = listIndex;
            this.elementIndex = elementIndex;
        }
    }

    public static List<Integer> mergeKSortedLists(List<List<Integer>> lists) {
        PriorityQueue<Pair> minHeap = new PriorityQueue<>(Comparator.comparingInt(p -> p.value));
        List<Integer> result = new ArrayList<>();

        // Initialize heap with first element of each list
        for (int i = 0; i < lists.size(); i++) {
            if (!lists.get(i).isEmpty()) {
                minHeap.offer(new Pair(lists.get(i).get(0), i, 0));
            }
        }

        while (!minHeap.isEmpty()) {
            Pair current = minHeap.poll();
            result.add(current.value);

            // Add next element from the same list
            int nextIndex = current.elementIndex + 1;
            if (nextIndex < lists.get(current.listIndex).size()) {
                int nextValue = lists.get(current.listIndex).get(nextIndex);
                minHeap.offer(new Pair(nextValue, current.listIndex, nextIndex));
            }
        }

        return result;
    }

    public static void main(String[] args) {
        List<List<Integer>> input = List.of(
            List.of(1, 4, 5),
            List.of(1, 3, 4),
            List.of(2, 6)
        );

        List<Integer> merged = mergeKSortedLists(input);
        System.out.println(merged); // Output: [1, 1, 2, 3, 4, 4, 5, 6]
    }
}
