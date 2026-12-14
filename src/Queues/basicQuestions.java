package Queues;

import java.util.Queue;
import java.util.LinkedList;

public class basicQuestions {

    static void printQueue(Queue<Integer> q) {
        Queue<Integer> q2 = new LinkedList<>();
//        for (int i = 0; i < q.size(); i++) { // This code is wrong because when you call "q.remove()" the size of the queue decreases which results in wrong answer
//            System.out.print(q.peek() + " ");
//            q2.add(q.remove());
//        }
//        for (int j = 0; j < q2.size(); j++) {
//            q.add(q2.poll());
//        }

        while (!q.isEmpty()) {
            System.out.print(q.peek() + " ");
            q2.add(q.remove());
        }
        System.out.println();
        while (!q2.isEmpty()) {
            q.add(q2.remove());
        }
    }

    static void printQueueReverse (Queue<Integer> q) { // It prints the queue in reverse order as well as reverses the queue
        if (q.isEmpty()) return;
        int ans = q.remove();
        printQueueReverse(q);
        System.out.print(ans + " ");
        q.add(ans);
    }

    static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        System.out.println(q);
        printQueue(q);
        printQueueReverse(q);
        System.out.println(q);

    }
}
