package DoublyLinkedList;

public class basics {

    public static class DNode {
        int val;
        DNode next; // null
        DNode prev; // null

        DNode (int val) {
            this.val = val;
        }
    }

    public static void displayAll (DNode head){
        DNode temp = head;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void displayAllReverse (DNode tail){
        DNode temp = tail;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void displayAllWithRandomNode (DNode random){
        DNode temp = random;
        // Move this temp backwards to the head
        while (temp.prev != null) {
            temp = temp.prev;
        }
        // Noe temp is at head
        // Print the list
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static DNode insertAtHead (DNode head, int data) {
        DNode t = new DNode (data);
        t.next = head;
        head.prev = t;
        head = t;
        return head;
    }

    public static void insertAtTail (DNode head, int data) {
        DNode temp = head;
        // Temp ko tail tak leke jaate hai
        while (temp.next != null) {
            temp = temp.next;
        }
        DNode t = new DNode(data);
        temp.next = t;
        t.prev = temp;
    }

    public static void insertAtIndex (DNode head, int data, int index) {

        DNode temp = head;
        for (int i = 0; i < index-1; i++) {
            temp = temp.next;
        }
        DNode t = new DNode(data);
        t.next = temp.next;
        temp.next = t;
        temp = t.next;
        t.prev = temp.prev;
        temp.prev = t;
    }

    public static void insertAtIndexSir (DNode head, int data, int index) {
        DNode temp = head;
        for (int i = 0; i < index-1; i++) {
            temp = temp.next;
        }
        DNode t = new DNode(data);
        temp.next.prev = t;
        t.prev = temp;
        t.next = temp.next;
        temp.next = t;
    }

    public static void insertAtIndexSir2 (DNode head, int data, int index) {
        DNode s = head;
        for (int i = 0; i < index-1; i++) {
            s = s.next;
        }
        DNode t = new DNode(data);
        DNode r = s.next;
        s.next = t;
        t.prev = s;
        t.next = r;
        r.prev = t;
    }

    public static DNode deleteAtHead (DNode head) {
        head = head.next;
        head.prev = null;
        return head;
    }

    public static void deleteAtTail (DNode tail){
        DNode temp = tail;
        while (temp.next!=null) {
            temp = temp.next;
        }
        temp = temp.prev;
        temp.next = null;
        tail = temp;
    }

    public static void deleteAtIndex (DNode head, int index) {
        DNode s = head;
        for (int i = 0; i < index-1; i++) {
            s = s.next;
        }
        DNode r = s.next.next;
        s.next = r; // temp.next = temp.next.next;
        r.prev = s; // temp.next.prev = temp;
    }

    static void main(String[] args) {
        // 4 10 2 99 13
        DNode a = new DNode(4);
        DNode b = new DNode(10);
        DNode c = new DNode(2);
        DNode d = new DNode(99);
        DNode e = new DNode(13);

        a.prev = null;
        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.prev = d;
        e.next = null;

//        displayAll(a);
//        displayAllReverse(e);
//        displayAllWithRandomNode(e);
//        DNode newhead = insertAtHead(a, 30);
//        displayAll(newhead);
//        insertAtTail(a, 90);
        insertAtIndex(a, 56, 3);
//        displayAll(a);
        insertAtIndexSir(a, 66,4);
//        displayAll(a);
        insertAtIndexSir2(a, 76, 2);
        displayAll(a);
//        displayAllReverse(e);

//        deleteAtTail(e);
//        deleteAtIndex(a, 2);
        DNode ans = deleteAtHead(a);
        displayAll(ans);


    }
}
