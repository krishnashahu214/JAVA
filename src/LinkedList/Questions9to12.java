package LinkedList;

public class Questions9to12 {

       public static class ListNode {
          int val;
          ListNode next;
          ListNode() {}
          ListNode(int val) { this.val = val; }
          ListNode(int val, ListNode next) { this.val = val; this.next = next; }
      }

      static void printList (ListNode head){
           ListNode temp = head;
           while (temp != null){
               System.out.print(temp.val + " ");
               temp = temp.next;
           }
          System.out.println();
      }

      static void question9(){

      } // MCQ

    static void question10(){
        // LeetCode question no. 21. Merge Two Sorted Lists
    } // Merge Two Sorted Lists O(n) space

    static void question11(){
           // LeetCode question no. 21. Merge Two Sorted Lists
    } // Merge Two Sorted Lists O(1) space

    static ListNode question12 (ListNode head){

        ListNode oddhead = new ListNode(1);
        ListNode evenhead = new ListNode(2);
        ListNode odd = oddhead;
        ListNode even = evenhead;
        ListNode temp = head;
        while (temp != null){
            if (temp.val % 2 == 0){
                even.next = temp;
                even = temp;
            }
            else {
//                System.out.print(odd.val + " ");
                odd.next = temp;
                odd = temp;
            }
            temp = temp.next;
        }
//        System.out.println(oddhead.val);
//        System.out.println(odd.val);
//        System.out.println(evenhead.val);
//        System.out.println(even.val);
        head = oddhead.next;
        odd.next = evenhead.next;
        even.next = null;
//        System.out.println(head);
        return head;
    } // Split Linked list into 2 lists with odd and even values. Then join them both in order of odd followed by even.

    static void main(String [] args) {

        // Create nodes with odd and even values

        ListNode n1 = new ListNode(1);   // odd
        ListNode n2 = new ListNode(2);   // even
        ListNode n3 = new ListNode(3);   // odd
        ListNode n4 = new ListNode(4);   // even
        ListNode n5 = new ListNode(5);   // odd


        // Link them together

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        // Head of the list
        ListNode head = n1;

        // Display the list
//        printList(head);

        ListNode ans  = question12(n1);
        printList(ans);

    }
}
