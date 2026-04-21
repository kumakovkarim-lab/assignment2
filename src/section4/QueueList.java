package section4;

import section2.IntList;

public class QueueList {
    private IntList list;
    private int size;

    public QueueList() {
        list = new IntList();
        size = 0;
    }

    public void enqueue(int value) {
        list.add(value);
        size++;
    }

    public int dequeue() {
        if (size == 0) return -1;
        int value = list.head.value;
        list.head = list.head.next;
        size--;
        return value;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}