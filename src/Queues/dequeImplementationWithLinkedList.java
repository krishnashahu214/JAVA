package Queues;

public class dequeImplementationWithLinkedList {

    public static class Node {
        int val;
        Node next;
        Node prev;
        Node (int val) {
            this.val = val;
        }
    }

    public static class deque {
        private Node head = null;
        private Node tail = null;
        int size = 0;

        public void add(int value) {
            Node temp = new Node (value);
            if (size == 0) {
                head = tail = temp;
            }
            else {
                tail.next = temp;
                temp.prev = tail;
                tail = temp;
            }
            size++;
        }

        public void addLast(int value) {
            Node temp = new Node (value);
            if (size == 0) {
                head = tail = temp;
            }
            else {
                tail.next = temp;
                temp.prev = tail;
                tail = temp;
            }
            size++;
        }

        public void addFirst(int value) {
            Node temp = new Node (value);
            if (size == 0) {
                head = tail = temp;
            }
            else {
                temp.next = head;
                head.prev = temp;
                head = temp;
            }
            size++;
        }

        public int remove () throws Exception {
            if (size <= 0) {
                throw new Exception ("Queue is empty!");
            }
            int x = head.val;
            head = head.next;
            size--;
            return x;
        }

        public int removeFirst () throws Exception {
            int x = head.val;
            if (size == 0) {
                throw new Exception ("Deque is empty!");
            }
            else {
                head = head.next;
                size--;
            }
            return x;
        }

        public int removeLast () throws Exception {
            if (size == 0) {
                throw new Exception("Deque is Empty!");
            }
            int x = tail.val;
            tail = tail.prev;
            size--;
            return x;
        }

        public boolean removeAll () throws Exception {
            if (size == 0) return false;
            tail = null;
            head = null;
            size = 0;
            return true;
        }

        public int get () throws Exception {
            if (size == 0) {
                throw new Exception("Deque is Empty!");
            }
            else return head.val;
        }

        public int getFirst () throws Exception {
            if (size == 0) {
                throw new Exception("Deque is Empty!");
            }
            else return head.val;
        }

        public int getLast () throws Exception {
            if (size == 0) {
                throw new Exception("Deque is Empty!");
            }
            else return tail.val;
        }

        public boolean removeFirstOccurrence (int value) throws Exception {
            Node temp = head;
            if (size == 0) {
                throw new Exception("Queue is empty!");
            }
            if (head.val == value) {
                head = head.next;
                size--;
                return true;
            }
            if (tail.val == value) {
                tail = tail.prev;
                tail.next = null;
                size--;
                return true;
            }
            while (temp!=tail.next ){
                if (temp.val == value) break;
                temp = temp.next;
            }
            if (temp == tail.next) {
                return false;
            }
            else {
                temp.next.prev = temp.prev;
                temp.prev.next = temp.next;
                size--;
                return true;
            }
        }

        public boolean removeLastOccurrence (int value) throws Exception{
            Node temp = head;
            if (size == 0) {
                throw new Exception("Queue is empty!");
            }
            else if (size == 1) {
                remove();
                return true;
            }
            Node pointer = null;
            while (temp!=tail.next) {
                if (temp.val == value) pointer = temp;
                temp = temp.next;
            }
            if (pointer == null ) return false;
            else if (pointer == tail) {
                removeLast();
                return true;
            } else if (pointer == head) {
                removeFirst();
                return true;
            } else {
                pointer.next.prev = pointer.prev;
                pointer.prev.next = pointer.next;
                size--;
                return true;
            }
        }

        public void printDeque () {
            Node temp = head;
            if (size==0) {
                System.out.println();
                return;
            }
            while ( temp!=tail.next) {
                System.out.print(temp.val+" ");
                temp = temp.next;
            }
            System.out.println();
        }


        }

        static void main(String[] args) throws Exception {
            Node a = new Node(1);
            Node b = new Node(2);
            Node c = new Node(3);
            Node d = new Node(4);
            Node e = new Node(5);
            a.next = b;
            b.prev = a;
            b.next = c;
            c.prev = b;
            c.next = d;
            d.prev = c;
            d.next = e;
            e.prev = d;
            e.next = null;
            a.prev = null;

            Node head = a;
            Node tail = e;

            deque dq = new deque();

            dq.add(1);
//            dq.add(2);
//            dq.add(1);
//            dq.add(2);
//            dq.add(5);
//            dq.printDeque(); // [1, 2, 1, 2, 5]
//            dq.addFirst(6);;
//            dq.printDeque(); // [6, 1, 2, 1, 2, 5]
//            dq.addLast(9);
//            dq.printDeque(); // [6, 1, 2, 1, 2, 5, 9]
//            dq.removeFirst();
//            dq.printDeque(); // [1, 2, 1, 2, 5, 9]
//            dq.removeLast();
//            dq.printDeque(); // [1, 2, 1, 2, 5]
//            dq.removeFirstOccurrence(1);
//            dq.printDeque(); // [2, 1, 2, 5]
//            System.out.println(dq.removeLastOccurrence(2)); // true
//            dq.printDeque(); // [2, 1, 5]
//            System.out.println(dq.getFirst()); // 2
//            System.out.println(dq.getLast()); // 5
//            System.out.println(dq.removeAll()); // true
//            dq.printDeque(); // []

            dq.removeFirstOccurrence(1);
//            dq.remove();
            dq.addFirst(9);
            dq.addLast(1);
//            dq.removeLast();
//            dq.removeLast();
            dq.addFirst(1);
            dq.removeLastOccurrence(1);
            dq.removeFirstOccurrence(9);
            System.out.println(dq.removeFirstOccurrence(9));
            dq.printDeque();
    }
}
