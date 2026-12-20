package chapter13;

import java.util.Comparator;

public class DinosaurPriorityQueue {
    private final java.util.PriorityQueue<Dinosaur> queue;

    public DinosaurPriorityQueue(Comparator<Dinosaur> comparator) {
        this.queue = new java.util.PriorityQueue<>(comparator);
    }

    public void enqueue(Dinosaur dino) {
        queue.offer(dino);
    }

    public Dinosaur dequeue() {
        return queue.poll();
    }

    public Dinosaur peek() {
        return queue.peek();
    }

    public int size() {
        return queue.size();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}