package Exercicio_2;

import java.util.*;

public class Exercicio_2 {

    // Classe auxiliar que representa cada entrada do heap
    static class HeapNode {
        int value;      // valor atual
        int listIndex;  // índice da lista de onde veio
        int elementIndex; // índice dentro da lista

        HeapNode(int value, int listIndex, int elementIndex) {
            this.value = value;
            this.listIndex = listIndex;
            this.elementIndex = elementIndex;
        }
    }

    public static List<Integer> mergeKSortedLists(List<List<Integer>> lists) {

        PriorityQueue<HeapNode> minHeap =
            new PriorityQueue<>(Comparator.comparingInt(a -> a.value));

        List<Integer> result = new ArrayList<>();

        // Insere o primeiro elemento de cada lista no heap
        for (int i = 0; i < lists.size(); i++) {
            if (!lists.get(i).isEmpty()) {
                minHeap.add(new HeapNode(lists.get(i).get(0), i, 0));
            }
        }

        // Processa o heap
        while (!minHeap.isEmpty()) {
            HeapNode node = minHeap.poll();
            result.add(node.value);

            // Pega o próximo elemento da mesma lista
            int nextIndex = node.elementIndex + 1;

            if (nextIndex < lists.get(node.listIndex).size()) {
                int nextValue = lists.get(node.listIndex).get(nextIndex);
                minHeap.add(new HeapNode(nextValue, node.listIndex, nextIndex));
            }
        }

        return result;
    }

    // Teste rápido
    public static void main(String[] args) {
        List<List<Integer>> lists = new ArrayList<>();
        
        lists.add(Arrays.asList(1, 4, 5));
        lists.add(Arrays.asList(1, 3, 4));
        lists.add(Arrays.asList(2, 6));

        List<Integer> merged = mergeKSortedLists(lists);

        System.out.println("Lista mesclada: " + merged);
        // Saída esperada: [1, 1, 2, 3, 4, 4, 5, 6]
    }
}
