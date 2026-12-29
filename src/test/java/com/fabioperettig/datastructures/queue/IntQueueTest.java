package com.fabioperettig.datastructures.queue;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

public class IntQueueTest {

    private IntQueue intQueue;

    @BeforeEach
    void setup() {
        intQueue = new IntQueue();
    }

    @Test
    void shouldStartEmpty() {

        assertTrue(intQueue.isEmpty());
    }

    @Test
    void shouldIncreaseOnEnqueueAndShowFrontAndRear() {

        intQueue.enqueue(10);

        assertFalse(intQueue.isEmpty());
        assertEquals(1,intQueue.size());
        assertEquals(10, intQueue.rear());
        assertEquals(10, intQueue.front());

        intQueue.enqueue(20);

        assertEquals(2,intQueue.size());
        assertEquals(20, intQueue.rear());
        assertEquals(10, intQueue.front());

        intQueue.enqueue(30);

        assertEquals(3,intQueue.size());
        assertEquals(30, intQueue.rear());
        assertEquals(10, intQueue.front());
    }

    @Test
    void shouldDecreaseOnDequeueAndShowRearAndFront() {

        intQueue.enqueue(10);
        intQueue.enqueue(20);
        intQueue.enqueue(30);

        assertFalse(intQueue.isEmpty());
        assertEquals(3,intQueue.size());
        assertEquals(30, intQueue.rear());
        assertEquals(10, intQueue.front());

        intQueue.dequeue();

        assertEquals(2,intQueue.size());
        assertEquals(30, intQueue.rear());
        assertEquals(20, intQueue.front());

        intQueue.dequeue();

        assertEquals(1,intQueue.size());
        assertEquals(30, intQueue.rear());
        assertEquals(30, intQueue.front());

        intQueue.dequeue();

        assertTrue(intQueue.isEmpty());
    }

    @Test
    void shouldThrowExceptionOnDequeue() {
        assertThrows(NoSuchElementException.class, intQueue::dequeue);
    }

    @Test
    void shouldThrowExceptionOnFront() {
        assertThrows(NoSuchElementException.class, intQueue::front);
    }
}
