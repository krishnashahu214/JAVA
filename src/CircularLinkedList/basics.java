package CircularLinkedList;

public class basics {

    public static class Node {
        int val;
        Node next;
        Node (int data){
            val = data;
        }
    }

    static void printCircularList (Node head) {
        Node temp = head.next;
        System.out.print(head.val + " ");
        while (temp != head) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    static Node deleteAtHead (Node head) {
        Node temp =  head.next;
        while (temp.next != head) {
            temp = temp.next;
        }
        temp.next = temp.next.next;
        return temp.next;
    }

    static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(4);
        Node c = new Node(3);
        Node d = new Node(2);
        Node e = new Node(1);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = a;

        printCircularList(a);
        Node ans = deleteAtHead(a);
        printCircularList(ans);
        Node ans2 = deleteAtHead(ans);
        printCircularList(ans2);


    }
}
