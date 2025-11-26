package Exercicio_5;

import java.util.*;

public class Exercicio_5 {

    // Max-Heap (metade menor) → guarda os menores números, maior fica no topo
    private PriorityQueue<Integer> lower = new PriorityQueue<>(Comparator.reverseOrder());

    // Min-Heap (metade maior) → guarda os maiores números, menor fica no topo
    private PriorityQueue<Integer> upper = new PriorityQueue<>();


    // Adiciona número no fluxo
    public void addNum(int num) {

        if (lower.isEmpty() || num <= lower.peek()) {
            lower.add(num);
        } else {
            upper.add(num);
        }

        // Balancear tamanhos
        if (lower.size() > upper.size() + 1) {
            upper.add(lower.poll());
        } 
        else if (upper.size() > lower.size()) {
            lower.add(upper.poll());
        }
    }


    // Retorna a mediana atual
    public double findMedian() {
        if (lower.size() > upper.size()) {
            return lower.peek();
        }
        return (lower.peek() + upper.peek()) / 2.0;
    }


    public static void main(String[] args) {

        Exercicio_5 mf = new Exercicio_5();

        System.out.println("----- TESTE DE MEDIANA -----");
        System.out.println("Valores inseridos na ordem:");

        int[] valores = {5, 2, 10, 4};

        for (int v : valores) {
            System.out.println("Inserindo: " + v);
            mf.addNum(v);
        }

        System.out.println("\nApós inserir [5, 2, 10, 4]:");
        System.out.println("Mediana atual: " + mf.findMedian()); // 4.5


        System.out.println("\nInserindo valor adicional: 3");
        mf.addNum(3);

        System.out.println("Agora a mediana é: " + mf.findMedian()); // 4
    }
}
