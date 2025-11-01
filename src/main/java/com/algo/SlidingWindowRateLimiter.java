package com.com.algo;

import java.util.*;

public class SlidingWindowRateLimiter {
    private final int maxRequests;
    private final long windowSizeMillis;
    private final Map<String, Deque<Long>> userRequestMap;

    public SlidingWindowRateLimiter(int maxRequests, long windowSizeMillis) {
        this.maxRequests = maxRequests;
        this.windowSizeMillis = windowSizeMillis;
        this.userRequestMap = new HashMap<>();
    }

    public synchronized boolean allowRequest(String userId) {
        long now = System.currentTimeMillis();
        userRequestMap.putIfAbsent(userId, new LinkedList<>());
        Deque<Long> timestamps = userRequestMap.get(userId);

        // Remove expired timestamps
        while (!timestamps.isEmpty() && now - timestamps.peekFirst() >= windowSizeMillis) {
            timestamps.pollFirst();
        }

        if (timestamps.size() < maxRequests) {
            timestamps.offerLast(now);
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        SlidingWindowRateLimiter limiter = new SlidingWindowRateLimiter(3, 1000); // 3 reqs/sec

        String user = "user123";
        for (int i = 0; i < 5; i++) {
            System.out.println("Request " + i + ": " + limiter.allowRequest(user));
            Thread.sleep(250); // simulate time between requests
        }
    }
}