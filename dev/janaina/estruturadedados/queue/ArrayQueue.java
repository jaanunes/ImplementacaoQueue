package dev.janaina.estruturadedados.queue;


public class ArrayQueue<T> implements Queue<T> {

    private T[] items;
    private int head;
    private int tail;
    private int count;
    private int capacity;

    @SuppressWarnings("unchecked")
    public ArrayQueue(int capacity) {
        this.capacity = capacity;
        this.items = (T[]) new Object[capacity];

        this.head = 0;
        this.tail = 0;
        this.count = 0;
    }

    public boolean isFull() {
        return count == capacity;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public void push(T element) {

        if (isFull()) {
            throw new RuntimeException("Queue Overflow");
        }

        items[tail] = element;
        tail = (tail + 1) % capacity;
        count++;
    }

    @Override
    public T pop() {

        if (isEmpty()) {
            throw new RuntimeException("Queue Underflow");
        }

        T removed = items[head];
        items[head] = null;

        head = (head + 1) % capacity;
        count--;

        return removed;
    }

    @Override
    public T peek() {

        if (isEmpty()) {
            return null;
        }

        return items[head];
    }

    @Override
    public T back() {

        if (isEmpty()) {
            return null;
        }

        int lastIndex = (tail - 1 + capacity) % capacity;

        return items[lastIndex];
    }

    @Override
    public void clear() {

        for (int i = 0; i < capacity; i++) {
            items[i] = null;
        }

        head = 0;
        tail = 0;
        count = 0;
    }

    @Override
    public void display() {

        System.out.print("Fila atual: [");

        for (int i = 0; i < count; i++) {

            int index = (head + i) % capacity;

            System.out.print(items[index]);

            if (i < count - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}
