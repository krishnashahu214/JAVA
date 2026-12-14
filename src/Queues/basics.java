package Queues;
import java.util.*;

public class basics {
    static void main(String[] args) {
        Queue<Integer>q = new ArrayDeque<>();
        q.add(5);
        q.add(0);
        q.add(9);
        q.add(3);
        q.add(7);
        System.out.println(q);
        System.out.println(q.remove());
        q.add(1);
        q.add(2);
        System.out.println(q);
        System.out.println(q.element());
        System.out.println(q.peek());

        q.poll();
        System.out.println(q);
        q.offer(2);
    }
}
