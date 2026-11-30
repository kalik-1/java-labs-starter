package edu.course.lab06;

import java.util.LinkedList;
import java.util.NoSuchElementException;

public final class Stack<T> {
    private T value;
    private LinkedList<T> stack = new LinkedList<T>();

    public void push(T value) {
        if(value != null) {
            stack.add(value);
        }
    }
    public T pop() { 
        try {
        value = stack.get(stack.size() - 1);
        stack.remove(stack.size() - 1);
        return(value);
        } catch(NoSuchElementException nseexc) {
            throw new NoSuchElementException(String.format("Cannot delete from empty stack, exception cause: %s", nseexc));
        }
    }
    public T peek() {
        try {
        return(stack.get(stack.size() - 1));
        } catch(NoSuchElementException nseexc) {
            throw new NoSuchElementException(String.format("Stack is empty, exception cause: %s", nseexc));
        }
    }
    public int size() {
        return(stack.size());
    }
    public boolean isEmpty() {
        return(stack.get(0) == null);
    }
}
