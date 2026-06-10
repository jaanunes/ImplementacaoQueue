package dev.janaina.estruturadedados.queue.tests;

import dev.janaina.estruturadedados.queue.ArrayQueue;

public class ArrayTest
{
    public static void main(String[] args)
    {

        System.out.println("=== TESTE ARRAY QUEUE ===");

        ArrayQueue<Integer> queue = new ArrayQueue<>(3);

        // Teste fila vazia
        System.out.println("Fila vazia? " + queue.isEmpty());

        // Inserções
        queue.push(10);
        queue.push(20);
        queue.push(30);

        // Peek e Back
        System.out.println("Primeiro: " + queue.peek());
        System.out.println("Último: " + queue.back());

        // Overflow
        try {
            queue.push(40);
        } catch (RuntimeException e) {
            System.out.println("Overflow detectado!");
        }

        // FIFO
        System.out.println("Removido: " + queue.pop());
        System.out.println("Removido: " + queue.pop());

        queue.push(40);
        queue.push(50);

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

