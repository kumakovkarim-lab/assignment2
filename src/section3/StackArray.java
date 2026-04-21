package section3;

import section1.IntArray;

public class StackArray {
    private IntArray array;

    public StackArray() {
        array = new IntArray();
    }

    public void push(int value) {
        array.add(value);
    }

    public int pop() {
        if (isEmpty()) {
            return -1;
        }
        int lastIndex = array.size() - 1;
        int value = array.get(lastIndex);
        array.removeLast();
        return value;
    }

    public boolean isEmpty() {
        return array.size() == 0;
    }
}