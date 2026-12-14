package LinkedList;

public class basics {

    public static void printList(Node head){
//        Node temp = head; // We are not creating a new Node, we are just pointing Node temp to Node a
        while (head != null){
            System.out.print(head.data + " ");
            head = head.next;
        }
    }

    public static void printListRecursive(Node head){
        if (head == null) return;
        System.out.print(head.data + " ");
        printListRecursive(head.next);
    }

    public static void printListRecursiveReverse(Node head){
        if (head == null) return;
        printListRecursiveReverse(head.next);
        System.out.print(head.data + " ");
    }

    public static int length(Node a){
        int count = 0;
        while (a != null){
            count++;
            a = a.next;
        }
        return count;
    }

    public static void insertAtEnd (Node head, int data){
        Node temp = new Node(data);
        Node t = head;
        while (t.next!=null){
            t = t.next;
        }
        t.next = temp;
    }

    public static void insertAtEndTail (Node tail, int data){
        tail.next = new Node(data);
    }

    public static class Node{
        int data; // This is the value of the particular Node
        Node next; // This contains the address of the next Node
        Node(int data){
            this.data = data;
        }
    }

    static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(3);
        Node c = new Node(9);
        Node d = new Node(8);
        Node e = new Node(16);
        Node f = new Node(100);

//        a.data = 1; // We wrote constructor to initialize the data variable at the time of creating the object
//        b.data = 2;
//        c.data = 3;
//        d.data = 4;
//        e.data = 5;

        a.next = b; // a -> b c d e
//        System.out.println(b); // $Node@8efb846
//        System.out.println(a.next); // $Node@8efb846

        b.next = c; // a -> b -> c d e f
        c.next = d; // a -> b -> c -> d e f
        d.next = e; // a -> b -> c -> d -> e f
        e.next = f; // a -> b -> c -> d -> e -> f

//        System.out.println(a.data);
//        System.out.println(b.data);
//        System.out.println(c.data);
//        System.out.println(d.data);
//        System.out.println(e.data);

        // Written by self but less space complexity efficient
//        Node head = new Node(0);
//        head.next = a;
//        while (head.next != null){
//            System.out.print(head.next.data + " ");
//            head.next = head.next.next;
//        }
//
//        System.out.println();

        // Sir taught method
//        Node temp = a; // We are not creating a new Node, we are just pointing Node temp to Node a
//        while (temp != null){
//            System.out.print(temp.data + " ");
//            temp = temp.next;
//        }
        /*
        If we write a for loop with predefined size "(for (int i = 1; i <= 6; i++)" then
        "Exception in thread "main" java.lang.NullPointerException: Cannot read field "data" because "temp" is null
        at LinkedList.basics.main(basics.java:52)"
        this error will be raised
        */

//        printList(a);
//        System.out.println();
//        printListRecursive(a);
//        System.out.println();
//        printListRecursiveReverse(a);

        System.out.println(length(a));

        insertAtEnd(a, 90); // If head is given
        printList(a);

        System.out.println();
        insertAtEndTail(f.next, 87); // If tail is given
        printList(a);

    }
}
