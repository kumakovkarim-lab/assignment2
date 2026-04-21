package section5;

import section1.IntArray;

public class MinHeap {
    private IntArray array;

    public MinHeap() {
        array = new IntArray();
    }

    public void insert(int value) {
        array.add(value);
        int current = array.size() - 1;

        while (current > 0) {
            int parent = (current - 1) / 2;
            if (array.get(current) < array.get(parent)) {
                swap(current, parent);
                current = parent;
            } else {
                break;
            }
        }
    }

    public int extractMin() {
        if (array.size() == 0) {
            return -1;
        }

        int min = array.get(0);
        int lastValue = array.get(array.size() - 1);
        array.set(0, lastValue);
        array.removeLast();

        if (array.size() > 0) {
            heapify(0);
        }

        return min;
    }

    private void heapify(int index) {
        int left = 2 * index + 1;
        int right = 2 * index + 2;
        int smallest = index;

        if (left < array.size() && array.get(left) < array.get(smallest)) {
            smallest = left;
        }
        if (right < array.size() && array.get(right) < array.get(smallest)) {
            smallest = right;
        }

        if (smallest != index) {
            swap(index, smallest);
            heapify(smallest);
        }
    }

    private void swap(int i, int j) {
        int temp = array.get(i);
        array.set(i, array.get(j));
        array.set(j, temp);
    }

    public int size() {
        return array.size();
    }
}