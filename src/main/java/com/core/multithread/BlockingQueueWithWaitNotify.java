package com.com.core.multithread;

import java.util.LinkedList;
import java.util.Queue;

public class BlockingQueueWithWaitNotify<T> {
    private final Queue<T> queue = new LinkedList<>();
    private final int capacity;

    public BlockingQueueWithWaitNotify(int capacity) {
        this.capacity = capacity;
    }

    public void put(T item) throws InterruptedException {
        synchronized (this) {
            while (queue.size() == capacity) {
                wait(); // wait until space is available
            }
            queue.offer(item);
            System.out.println("Produced: " + item);
            notify(); // notify consumer
        }
    }

    public T take() throws InterruptedException {
        synchronized (this) {
            while (queue.isEmpty()) {
                wait(); // wait until item is available
            }
            T item = queue.poll();
            System.out.println("Consumed: " + item);
            notify(); // notify producer
            return item;
        }
    }
}
