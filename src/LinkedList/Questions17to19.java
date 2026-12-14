package LinkedList;

public class Questions17to19 {

    public static class ListNode {
        int data;
        ListNode next;

        ListNode (int data){
            this.data = data;
        }
    }

    static void printList (ListNode head){
        ListNode temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void question17 () {
        // LeetCode question no. 2130. Maximum Twin Sum of a Linked List
    } // Maximum twin sum of a linked list

    public static ListNode question18Sir (ListNode head){
        ListNode odd = new ListNode(0);
        ListNode even = new ListNode(0);
        ListNode tempo = odd;
        ListNode tempe = even;
        ListNode temp = head;

        while (temp != null){
            tempo.next = temp;
            tempo = temp;
            temp = temp.next;

            tempe.next = temp;
            if (temp == null) break;
            tempe = temp;
            temp = temp.next;
        }
        odd = odd.next;
        even = even.next;
        tempo.next = even;
        return odd;
    } // Odd even linked list

    static ListNode question18 (ListNode head){
        if (head == null) return null;
        if (head.next == null) return head;
        ListNode even = head;
        ListNode odd = head.next;
        ListNode oddhead = odd;
        if (odd.next == null) return head;
        ListNode temp = odd.next;

        while (temp != null){
            even.next = temp;
            even = temp;
            temp = temp.next;
            odd.next = temp;
            odd = temp;
            if (temp != null){
                temp = temp.next;
            }
        }
        even.next = oddhead;
        return head;
    } // Odd even linked list

    static void question19 () {
        // LeetCode question no. 138. Copy List with Random Pointer
    } // Copy List with random pointer

    static void main(String[] args) {
        ListNode a = new ListNode(1);
        ListNode b = new ListNode(2);
        ListNode c = new ListNode(3);
        ListNode d = new ListNode(4);
        ListNode e = new ListNode(5);
        ListNode f = new ListNode(6);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = null;

        printList(question18Sir(a));
        printList(question18(a));

    }
}
