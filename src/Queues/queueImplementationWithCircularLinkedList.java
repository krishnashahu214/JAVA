package Queues;

public class queueImplementationWithCircularLinkedList {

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

        void add (int value) {
            Node temp = new Node(value);
            if (head == null) {
                head = tail = temp;
            }
            else {
                tail.next = temp;
                tail = temp;
            }
            size++;
            tail.next = head;
        }

        int remove () throws Exception{
            if (size == 0) {
                throw new Exception ("Queue is Empty");
            }
            int x = head.val;
            head = head.next;
            tail.next = head;
            size--;
            return x;
        }

        int peek () throws Exception {
            if (size == 0) {
                throw new Exception("Queue is empty!");
            }
            return head.val;
        }

        boolean isEmpty () {
            return size == 0;
        }

        void printQueue () {
            Node temp = head.next;
            System.out.print(head.val+" ");
            while (temp!=head) {
                System.out.print(temp.val+" ");
                temp = temp.next;
            }
            System.out.println();
        }

    }

    static void main(String[] args) {
        queue q = new queue();
        q.add(1);
        q.printQueue();
    }
}
