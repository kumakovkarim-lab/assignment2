import section1.IntArray;
import section1.ArrayIntersection;
import section2.IntList;
import section3.StackArray;
import section3.StackQueue;
import section4.QueueList;
import section4.QueueStack;
import section5.HeapSortDescending;

public class main {
    public static void main(String[] args) {

        System.out.println("--- Section 1 ---");
        int[] arrayA = {1, 2, 3, 4, 5};
        int[] arrayB = {3, 4, 5, 6, 7};
        IntArray intersection = ArrayIntersection.intersect(arrayA, arrayB);
        for (int i = 0; i < intersection.size(); i++) {
            System.out.print(intersection.get(i) + " ");
        }
        System.out.println();

        System.out.println("--- Section 2 ---");
        IntList list = new IntList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.reverse();
        System.out.println(list.head.value);

        System.out.println("--- Section 3 ---");
        StackArray stack = new StackArray();
        stack.push(10);
        stack.push(20);
        System.out.println(stack.pop());

        System.out.println("--- Section 4 ---");
        QueueList queue = new QueueList();
        queue.enqueue(100);
        queue.enqueue(200);
        System.out.println(queue.dequeue());

        System.out.println("--- Section 5 ---");
        int[] unsortedData = {5, 2, 9, 1, 3};
        HeapSortDescending.sort(unsortedData);
        for (int i = 0; i < unsortedData.length; i++) {
            System.out.print(unsortedData[i] + " ");
        }
        System.out.println();
    }
}