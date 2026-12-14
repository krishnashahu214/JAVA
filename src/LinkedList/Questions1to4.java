package LinkedList;

public class Questions1to4 {

    public static class Node {
        int data;
        Node next;
        Node (int data){
            this.data = data;
        }
    }


    static void question1 (){
        /*
        LeetCode Question no. 237. Delete Node in a Linked List
         */
    }

    static Node question2 (Node head, int n){
        /*
        Finding Nth Node from the end of linked list
         */
        Node temp = head;
        int size = 0;
        while (temp != null){
            temp = temp.next;
            size++;
        }
        if (n > size || n < 0) {
            return new Node(-1);
        }
        temp = head;
        int m = size - n + 1;
        for (int j = 1; j <= m-1; j++){
            temp = temp.next;
        }
        return temp;
    }

    static Node question2Approach2 (Node head, int n){ // Same question as above but this approach uses 1 pass
        Node slow = head;
        Node fast = head;

        for (int i = 1; i <= n; i++){
            fast = fast.next;
        }
        while (fast != null){
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }

    static Node question3 (Node head, int n){
        Node slow = head;
        Node fast = head;
        int i;
        for (i = 1; i <= n+1; i++){
            fast = fast.next;
            if (fast == null) break;;
        }
        while (fast != null){
            slow = slow.next;
            fast = fast.next;
        }
        if (slow == head && i <= n){
            head = head.next;
        }
        else {
            slow.next = slow.next.next;
        }
        return head;
    }

    static Node question3Sir (Node head, int n){
        Node slow =head;
        Node fast = head;
        for (int i = 1; i <= n; i++){
            fast = fast.next;
        }
        if (fast == null){
            head = head.next;
            return head;
        }
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }
//        if (slow == fast) {
//            head = head.next;
//            return head;
//        }
        slow.next = slow.next.next;
        return head;
    }

    static void printList (Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

   static void question4 () {
        /*
        LeetCode question no. 160. Intersection of Two Linked Lists
         */
   }


    static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(3);
        Node c = new Node(9);
        Node d = new Node(8);
        Node e = new Node(16);
        Node f = new Node(100);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;

//        5 -> 3 -> 9 -> 8 -> 16 -> 100

//        question1(); // LeetCode Question no. 237. Delete Node in a Linked List

//        Node ans = question2(a, 6); // Finding Nth Node from the end of linked list
//        System.out.println(ans.data); // This approach uses 2 pass
//
//        Node ans2 = question2Approach2(a, 6); // Finding Nth Node from the end of linked list
//        System.out.println(ans2.data); // This approach uses 1 pass

//        printList(a);
//        Node ans3= question3Sir(a, 1);
//        printList(ans3);

//        question4(); // LeetCode question no. 160. Intersection of Two Linked Lists


    }
}
