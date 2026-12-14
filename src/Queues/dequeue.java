package Queues;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class dequeue {
    static void main(String[] args) {
        Deque <Integer> dq = new ArrayDeque<>();
                    // OR
//        Deque <Integer> dq = new LinkedList<>();
                    // OR
//        Queue <Integer> q = new ArrayDeque<>();

        dq.add(1);
        dq.add(2);
        dq.add(1);
        dq.add(2);
        dq.add(5);
        System.out.println(dq);
        dq.addFirst(6);;
        System.out.println(dq);
        dq.addLast(9);
        System.out.println(dq);
        dq.removeFirst();
        System.out.println(dq);
        dq.removeLast();
        System.out.println(dq);
        dq.removeFirstOccurrence(1);
        System.out.println(dq);
        System.out.println(dq.removeLastOccurrence(2));
        System.out.println(dq);
        System.out.println(dq.getFirst());
        System.out.println(dq.getLast());
        System.out.println(dq.removeAll(dq));
        System.out.println(dq);


    }
}
