package dev.janaina.estruturadedados.queue;

public class LinkedQueue<T> implements Queue<T> {
    private Node<T> head;
    private Node<T> tail;
    private int size = 0;

    private final String QUEUE_EMPTY = "Queue is empty.";


    private static class Node<T> {
        T element;
        Node<T> next;

        Node(T element) {
            this.element = element;
            this.next = null;
        }
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void push(T element) {
        Node<T> newNode = new Node<>(element);
        if (size == 0) {
            head = newNode;
        } else {
            tail.next = newNode;
        }
        tail = newNode;
        size++;
    }

    @Override
    public T pop() {
        if (size == 0) {
            throw new RuntimeException(QUEUE_EMPTY);
        }

        T removed = head.element;
        head = head.next;
        size--;

        if (size == 0) {
            tail = null;
        }

        return removed;
    }

    @Override
    public T peek() { // Espia o início (head)
        if (size == 0) {
            return null;
        }
        return head.element;
    }

    @Override
    public T back() { // Espia o fim (tail)
        if (size == 0) {
            return null;
        }
        return tail.element;
    }

    @Override
    public void clear() { // Idêntico ao seu clear da LinkedList
        Node<T> current = head;
        while (current != null) {
            Node<T> nextNode = current.next;
            current.element = null;
            current.next = null;
            current = nextNode;
        }
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public String toString() { // Mantendo o padrão de exibição em StringBuilder que usou
        if (size == 0) {
            return "[]";
        }

        StringBuilder builder = new StringBuilder("[");
        Node<T> current = head;

        while (current != null) {
            builder.append(current.element);
            if (current.next != null) {
                builder.append(", ");
            }
            current = current.next;
        }

        builder.append("]");
        return builder.toString();
    }

    @Override
    public void display() {
        System.out.print("Fila atual: [");

        Node<T> current = head;
        while (current != null) {
            System.out.print(current.element);

            // Se houver um próximo nó, adiciona a vírgula para formatar
            if (current.next != null) {
                System.out.print(", ");
            }

            current = current.next; // Avança para o próximo nó
        }

        System.out.println("]");
    }

}

