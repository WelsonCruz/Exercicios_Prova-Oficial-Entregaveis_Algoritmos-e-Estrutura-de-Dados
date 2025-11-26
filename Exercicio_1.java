package Exercicio_1;

import java.util.*;

public class Exercicio_1 {

    public static List<Integer> findKthLargest(int[] arr, int k) {

        // Min-Heap (PriorityQueue padrão é Min-Heap em Java)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : arr) {
            minHeap.add(num);

            // Mantém o heap com no máximo K elementos
            if (minHeap.size() > k) {
                minHeap.poll(); // remove o menor elemento
            }
        }

        // Retorna os K maiores elementos
        return new ArrayList<>(minHeap);
    }

    // Teste rápido
    public static void main(String[] args) {

        int[] arr = {5, 12, 3, 1, 7, 19, 8};
        int k = 3;

        List<Integer> result = findKthLargest(arr, k);
        System.out.println("Os " + k + " maiores elementos são: " + result);
    }
}
