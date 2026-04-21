package section4;

import section3.StackArray;

public class QueueStack {
    private StackArray s1 = new StackArray();
    private StackArray s2 = new StackArray();

    public void enqueue(int value) {
        s1.push(value);
    }

    public int dequeue() {
        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }
        return s2.pop();
    }
}