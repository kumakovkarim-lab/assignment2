package section1;

public class IntArray {
    private int[] data;
    private int size;

    public IntArray() {
        data = new int[10];
        size = 0;
    }

    public void add(int value) {
        if (size == data.length) {
            int[] newData = new int[data.length * 2];
            for (int i = 0; i < data.length; i++) {
                newData[i] = data[i];
            }
            data = newData;
        }
        data[size] = value;
        size++;
    }

    public void removeLast() {
        if (size > 0) {
            size--;
        }
    }

    public void set(int index, int value) {
        if (index >= 0 && index < size) {
            data[index] = value;
        }
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            return -1;
        }
        return data[index];
    }

    public int size() {
        return size;
    }
}