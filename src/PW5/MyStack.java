package PW5;

import java.util.ArrayList;
import java.util.List;
// answer (4a) Belongs to the class rather than a specific instance,
// so it can be called without creating a ParenthesisMatching object.
public class MyStack<E> {
    private List<E> elements;
    private int capacity;

    public MyStack(int capacity) {
        this.capacity = capacity;
        this.elements = new ArrayList<>(capacity);
    }

    public int getCapacity() {
        return capacity;
    }

    public void push(E e) throws MaxCapacityException {
        if (elements.size() >= capacity) {
            throw new MaxCapacityException();
        }
        elements.add(e);
    }

    public E peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return elements.get(elements.size() - 1);
    }

    public E pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return elements.remove(elements.size() - 1);
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    @Override
    public String toString() {
        String top = isEmpty() ? "none" : String.valueOf(peek());
        return "MyStack{elements=" + elements + ", capacity=" + capacity + ", top=" + top + "}";
    }
}
