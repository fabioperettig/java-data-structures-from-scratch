package com.fabioperettig.datastructures.stack;

import java.util.EmptyStackException;

public class IntStack {
    private Node top;
    private int size;

    public IntStack() {
        this.top = null;
        this.size = 0;
    }

    public void push(int data) {
        Node n = new Node(data);

        n.next = top;
        top = n;

        size ++;
    }

    public int pop() {

        if (isEmpty()) {
            throw new EmptyStackException();
        }

        int removed = top.data;
        top = top.next;

        size --;
        return removed;
    }

    public int top() {

        if (isEmpty()) {
            throw new EmptyStackException();
        }

        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }

}

