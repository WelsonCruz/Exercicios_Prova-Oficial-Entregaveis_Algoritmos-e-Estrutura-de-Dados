package Exercicio_3;

import java.util.*;

public class Exercicio_3 {

    // Min-Heap → retorna o menor elemento
    private PriorityQueue<Integer> minHeap = new PriorityQueue<>();

    // Max-Heap → retorna o maior elemento
    private PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());

    // Frequência real dos elementos (controla remoção "preguiçosa")
    private Map<Integer, Integer> freq = new HashMap<>();



    public void insert(int value) {
        minHeap.add(value);
        maxHeap.add(value);
        freq.put(value, freq.getOrDefault(value, 0) + 1);
    }


 
    // Limpa elementos que já deveriam estar removidos
    private void cleanMinHeap() {
        while (!minHeap.isEmpty() && freq.getOrDefault(minHeap.peek(), 0) == 0) {
            minHeap.poll(); // remove lixo
        }
    }

    private void cleanMaxHeap() {
        while (!maxHeap.isEmpty() && freq.getOrDefault(maxHeap.peek(), 0) == 0) {
            maxHeap.poll(); // remove lixo
        }
    }




    public int getMin() {
        cleanMinHeap();
        if (minHeap.isEmpty()) throw new NoSuchElementException("Heap vazio!");
        return minHeap.peek();
    }

    public int getMax() {
        cleanMaxHeap();
        if (maxHeap.isEmpty()) throw new NoSuchElementException("Heap vazio!");
        return maxHeap.peek();
    }




    public int removeMin() {
        cleanMinHeap();
        int val = minHeap.poll();
        freq.put(val, freq.get(val) - 1);
        return val;
    }

    public int removeMax() {
        cleanMaxHeap();
        int val = maxHeap.poll();
        freq.put(val, freq.get(val) - 1);
        return val;
    }



    public static void main(String[] args) {
    	Exercicio_3 dpq = new Exercicio_3();

        dpq.insert(5);
        dpq.insert(1);
        dpq.insert(9);
        dpq.insert(3);
        dpq.insert(9);

        System.out.println(dpq.getMin()); // 1
        System.out.println(dpq.getMax()); // 9

        System.out.println(dpq.removeMin()); // 1
        System.out.println(dpq.removeMax()); // 9

        System.out.println(dpq.getMax()); // 9 (pois havia duas vezes)
        System.out.println(dpq.getMin()); // 3
    }
}
