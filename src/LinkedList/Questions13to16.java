package LinkedList;

public class Questions13to16 {

    public static class Node {
        int data;
        Node next;
        Node (int data){
            this.data = data;
        }
    }

    static void question13 (){
        // LeetCode question no. 83. Remove Duplicates from Sorted List
    } // Remove duplicates from sorted linked list

    static Node question14Recursively (Node head) {
        if (head.next == null) return head; // Base case
        Node a = new Node(head.data); // work
        (question14Recursively(head.next)).next = a; // recursion + work
        return a; // work

    } // Reverse a linked list recursively // Written by me and does not give perfect answer

    static Node question14RecursiveSir (Node head){
        if (head.next == null) return head;
        Node headNew = question14RecursiveSir(head.next);
        head.next.next = head;
        head.next = null;
        return headNew;
    } // Recursive implementation by sir for reversing a linked list

    static Node question15Iteratively (Node head){
        Node t = head;
        Node b = head;
        while (t.next != null){
            t = t.next;
        }
        while (b != t){
            Node c = b;
            b = b.next;
            c.next = t.next;
            t.next = c;
        }
        return t;
    } // Reverse a Linked List iteratively

    static Node question15IterativelySir (Node head){
        Node curr = head;
        Node agla = head;
        Node prev = null;

        while (curr != null){
            agla = curr.next;
            curr.next = prev;
            prev = curr;
            curr = agla;
        }
        return prev;
    } // Reverse a Linked List iteratively // More efficient method by sir

    static boolean question16CreatingNewList (Node head){
        Node temp = head;
        Node tempCopy = new Node(-1);
        Node copyHead = tempCopy;
        while (temp != null){
            Node copy = new Node(temp.data);
            copyHead.next = copy;
            copyHead = copyHead.next;
            temp = temp.next;
        }
        copyHead.next = null;
        temp = head;
        copyHead = tempCopy.next;
        Node ans = question15IterativelySir(copyHead);
        while (temp != null){
            if (temp.data != ans.data){
                return false;
            }
            ans = ans.next;
            temp = temp.next;
        }
        return true;
    } // This is the homework sir gave // Reversed Deep copy of linked list

    static  boolean question16(Node head){
        int size = 0;
        Node temp = head;
        while (temp != null){
            temp = temp.next;
            size++;
        }
        int index = size/2;
        Node prev = null;
        Node curr = head;
        Node agla = head;
        for (int i = 0; i < index; i++){
            agla = agla.next;
            curr.next = prev;
            prev = curr;
            curr = agla;
        }
        if (size % 2 != 0) {
            agla = agla.next;
        }
        while (prev != null){
            if (prev.data != agla.data){
                return false;
            }
            prev = prev.next;
            agla = agla.next;
        }
        return true;
    } // Palindrome linked list

    static void printList (Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    static void main(String[] args) {
        Node a = new Node (1);
        Node b = new Node (2);
        Node c = new Node (3);
        Node d = new Node (2);
        Node e = new Node (1);
        Node f = new Node(1);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
//        e.next = f;
//        f.next = null;

        printList(a);
//        printList(question15Iteratively(a));
//        Node t = a;
//        printList(question14Recursively(a));
//        printList(e);
//        printList(question14RecursiveSir(a));

//        printList(question15IterativelySir(a));

        System.out.println(question16(a));
    }
}
