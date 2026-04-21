package section5;

public class HeapSortDescending {
    public static void sort(int[] input) {
        MinHeap heap = new MinHeap();

        for (int i = 0; i < input.length; i++) {
            heap.insert(input[i]);
        }

        for (int i = input.length - 1; i >= 0; i--) {
            input[i] = heap.extractMin();
        }
    }
}