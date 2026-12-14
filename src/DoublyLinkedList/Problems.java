package DoublyLinkedList;

import java.util.Arrays;

public class Problems {

    public static class Node {
        int val;
        Node next;
        Node prev;
        Node child;
        Node (int data) {
            val = data;
        }
    }

    static boolean question1 (Node head) { // Palindrome Linked list
        Node l = head;
        Node r = head;

        while (r.next != null) {
            r = r.next;
        }

        while (l != r) {
            if (l.val != r.val) return false;
            l = l.next;
            if (l == r) return true;
            r = r.prev;
        }
        return true;
    } // Palindrome Linked list

    static void question2 (Node head, int target) {
        Node l = head;
        Node r = head;

        while (r.next != null) {
            r = r.next;
        }
//        System.out.println(r.val);

        while (l.val <= r.val) {
            int ans = l.val + r.val;
            if (ans == target) {
                System.out.println(l.val + " " + r.val);
                return;
            }
            else if (ans < target) {
                l = l.next;
            }
            else {
                r = r.prev;
            }
        }
    } // Two Sum

    static void question3 (Node head) {
        Node temp = head.next;
        Node c1 = null ;

        while (temp.next.next != null) {
            if (temp.prev.val < temp.val && temp.val > temp.next.val) {
                c1 = temp;
                break;
            }
            if (temp.prev.val > temp.val && temp.val < temp.next.val) {
                c1 = temp;
                break;
            }
            temp = temp.next;
        }

        Node temp2 = head;

        while (temp2.next.next != null) {
            temp2 = temp2.next;
        }

        Node r1 = null;
        while (temp2.prev.prev != null) {
            if (temp2.next.val < temp2.val && temp2.val > temp2.prev.val) {
                r1 = temp2;
                break;
            }
            if (temp2.next.val > temp2.val && temp2.val < temp2.prev.val) {
                r1 = temp2;
                break;
            }
            temp2 = temp2.prev;
        }

        int count = 0;
        if (c1 != null && r1 != null) {
            while (c1 != r1) {
                count++;
                c1 = c1.next;
            }
        }
        System.out.printf("The maximum distance between two critical points is : %d", count); // This is the maximum distance




        int min_dist = Integer.MAX_VALUE-100;
        count = Integer.MAX_VALUE-100;
        temp = head.next;

        while (temp.next.next != null) {
            if (temp.prev.val > temp.val && temp.val < temp.next.val) {
                if (count < min_dist) min_dist = count;
                count = 0;
//                temp = temp.next; // If you want how many nodes are there between two critical node use this code.
//                continue;
            }
            if (temp.prev.val < temp.val && temp.val > temp.next.val) {
                if (count < min_dist) min_dist = count;
                count = 0;
//                temp = temp.next;
//                continue;
            }
            count++;
            temp = temp.next;
        }

        System.out.println();
        System.out.println("The minimum distance between two critical points is : " + min_dist);




    } // Critical points max and min distances

    static Node flatten (Node head) {
        // LeetCode question no. 430. Flatten a Multilevel Doubly Linked List


        Node temp = head;

        while (temp!=null) {
            Node t = temp.next;
            if (temp.child != null) {
                Node c = flatten(temp.child);
                temp.next = c;
                c.prev = temp;

                while (c.next != null) {
                    c = c.next;
                }
                c.next = t;
                if (t != null) t.prev = c;
            }
            temp.child = null;
            temp = t;
        }
        return head;
    } // (question4) Flatten a Multilevel Doubly Linked List

    static void main(String[] args) {
        Node a = new Node (1);
        Node b = new Node (2);
        Node c = new Node (5);
        Node d = new Node (3);
        Node e = new Node (2);
        Node f = new Node (7);
        Node g = new Node (8);
        Node h = new Node (9);
        Node i = new Node (1);
        Node j = new Node (10);




        a.prev = null;
        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.prev = d;
        e.next = f;
        f.prev = e;
        f.next = g;
        g.prev = f;
        g.next = h;
        h.prev = f;
        h.next = i;
        i.prev = h;
        i.next = j;
        j.prev = i;
        j.next = null;


//        question2(a, 5);
        boolean ans = question1(a);
        System.out.println(ans);

        question3(a);
    }
}
