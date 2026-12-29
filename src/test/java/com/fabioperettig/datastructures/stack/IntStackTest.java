package com.fabioperettig.datastructures.stack;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.EmptyStackException;

public class IntStackTest {

    private IntStack intStack;

    @BeforeEach
    void setup(){
        intStack = new IntStack();
    }

    @Test
    void shouldStartEmpty() {

        assertTrue(intStack.isEmpty());
        assertEquals(0, intStack.size());
    }

    @Test
    void shouldIncreaseOnPush() {

        intStack.push(10);
        intStack.push(20);
        intStack.push(30);

        assertFalse(intStack.isEmpty());
        assertEquals(3, intStack.size());
    }

    @Test
    void shouldDecreaseOnPopAndShowTop() {

        intStack.push(10);
        intStack.push(20);
        intStack.push(30);

        assertEquals(30, intStack.top());
        assertEquals(3, intStack.size());

        intStack.pop();
        assertEquals(20, intStack.top());
        assertEquals(2, intStack.size());

        intStack.pop();
        assertEquals(10, intStack.top());
        assertEquals(1, intStack.size());

        intStack.pop();
        assertThrows(EmptyStackException.class, intStack::top);
        assertEquals(0, intStack.size());
    }

    @Test
    void shouldThrowExceptionOnPop() {
        assertThrows(EmptyStackException.class, intStack::pop);
    }

    @Test
    void shouldThrowExceptionOnTop() {
        assertThrows(EmptyStackException.class, intStack::top);
    }

}
