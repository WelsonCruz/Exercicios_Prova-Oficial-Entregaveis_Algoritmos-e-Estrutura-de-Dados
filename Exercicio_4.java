package Exercicio_4;

import java.util.Arrays;

public class Exercicio_4 {

    public static boolean isMinHeap(int[] arr) {

        int n = arr.length;

        // Verifica nós que têm pelo menos 1 filho
        for (int i = 0; i <= (n - 2) / 2; i++) {

            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < n && arr[i] > arr[left]) {
                return false;
            }

            if (right < n && arr[i] > arr[right]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[] heapValido   = {1, 3, 5, 7, 9, 10};
        int[] heapInvalido = {5, 3, 4, 10, 2};

        System.out.println("Testando arr: " + Arrays.toString(heapValido));
        System.out.println("Resultado: " + (isMinHeap(heapValido) ? 
                "É um Min-Heap válido!" : "NÃO é um Min-Heap."));
        System.out.println("---------------------------------------");

        System.out.println("Testando arr: " + Arrays.toString(heapInvalido));
        System.out.println("Resultado: " + (isMinHeap(heapInvalido) ? 
                "É um Min-Heap válido!" : "NÃO é um Min-Heap."));
    }
}
