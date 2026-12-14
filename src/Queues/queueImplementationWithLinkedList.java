package Queues;

public class queueImplementationWithLinkedList {

    public static class Node {
        int val;
        Node next;
        Node (int val) {
            this.val = val;
        }
    }

    public static class queue {
        private Node head = null;
        private Node tail = null;
        int size = 0;

        void add (int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = temp;
                tail = temp;
            }
            else {
                tail.next = temp;
                tail = temp;
            }
            size++;
        }

        int remove () {
            if (head == null) {
                System.out.print("Queue is empty!");
                return -1;
            }
            else {
                int x = head.val;
                head = head.next;
                size--;
                return x;
            }
        }

        int peek () {
            if (head == null) {
                System.out.print("Queue is empty!");
                return -1;
            }
            return head.val;
        }

        boolean isEmpty () {
            return size==0;
        }

        void displayQueue () {
            if (size == 0) {
                System.out.print("Queue is empty!");
                return;
            }
            Node temp = head;
            while (temp!=null) {
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        queue q = new queue();
//        q.displayQueue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        q.displayQueue();

        System.out.println(q.remove());
//        System.out.println(q.remove());
//        System.out.println(q.remove());
//        System.out.println(q.remove());
//        System.out.println(q.remove());
//        System.out.println(q.remove());
//        System.out.println(q.remove());

        System.out.println(q.peek());
        System.out.println(q.isEmpty());

    }

}
