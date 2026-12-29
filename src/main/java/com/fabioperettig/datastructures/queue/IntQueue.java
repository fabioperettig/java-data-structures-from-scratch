package com.fabioperettig.datastructures.queue;

import java.util.NoSuchElementException;

public class IntQueue {
    private Node front;
    private Node rear;
    private int size;

    public IntQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(int data) {
        Node n = new Node(data);

        if (isEmpty()) {
            front = n;
            rear = n;
        } else {
            rear.next = n;
            rear = n;
        }

        size ++;
    }

    public int dequeue() {

        if (isEmpty()) {
            throw new NoSuchElementException();
        }

        int removed = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        size --;
        return removed;
    }

    public int front() {

        if (isEmpty()) {
            throw new NoSuchElementException();
        }

        return front.data;
    }

    public int rear() {

        if (isEmpty()) {
            throw new NoSuchElementException();
        }

        return rear.data;
    }


    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }

}
