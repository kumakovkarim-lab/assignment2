package section3;

import section4.QueueList;

public class StackQueue {
    private QueueList q1 = new QueueList();
    private QueueList q2 = new QueueList();

    public void push(int value) {
        q2.enqueue(value);
        while (!q1.isEmpty()) {
            q2.enqueue(q1.dequeue());
        }
        QueueList temp = q1;
        q1 = q2;
        q2 = temp;
    }

    public int pop() {
        return q1.dequeue();
    }
}