package dev.janaina.estruturadedados.queue.tests;

import dev.janaina.estruturadedados.queue.LinkedQueue;

public class LinkedTest {

    public static void main(String[] args) {

        System.out.println("=== TESTE LINKED QUEUE ===");

        LinkedQueue<String> queue = new LinkedQueue<>();

        // Teste fila vazia
        System.out.println("Fila vazia? " + queue.isEmpty());

        // Inserções
        queue.push("A");
        queue.push("B");
        queue.push("C");

        // Peek e Back
        System.out.println("Primeiro: " + queue.peek());
        System.out.println("Último: " + queue.back());

        // FIFO
        System.out.println("Removido: " + queue.pop());
        System.out.println("Removido: " + queue.pop());

        queue.push("D");
        queue.push("E");

        queue.display();

        System.out.println("Tamanho: " + queue.size());

        // Limpeza
        queue.clear();

        System.out.println("Fila vazia após clear? " + queue.isEmpty());

        // Underflow
        try {
            queue.pop();
        } catch (RuntimeException e) {
            System.out.println("Underflow detectado!");
        }
    }
}
