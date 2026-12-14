package LinkedList;

public class LLImplementation {

    public static class Node{
        int data;
        Node next;
        Node (int data){
            this.data = data;
        }
    }

    public static class linkedlist{
        Node head = null;
        Node tail = null;
        int size = 0; // Time Complexity = O(1);

        void InsertAtEnd(int data){
            Node temp = new Node(data);
            if (head == null){
                head = temp;
            }
            else {
                tail.next = temp;
            }
            tail = temp;
            size++;
        }

        void insertAtBeginning (int data){
            Node temp = new Node(data);
            if (head == null){
                 InsertAtEnd(data); // head = temp; tail = temp; // head = tail = temp
            }
            else {
                temp.next = head;
                head = temp;
                size++;
            }
        }

        void insertAt(int idx, int data){
            Node t = new Node(data);
            Node temp = head;
            if (idx == 0) {
                insertAtBeginning(data);
                return;
            }
            else if (idx == size){
                InsertAtEnd(data);
                return;
            }
            else if (idx < 0 || idx > size) {
                System.out.println("Wrong Index");
                return;
            }
            for (int i = 1; i <= idx-1; i++){
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;
        }

        int getAt(int idx){
            Node temp = head;
            if (idx > size || idx < 0) {
                System.out.println("Wrong Index");
                return -1;
            }
            for (int i = 1; i <= idx; i++){
                temp = temp.next;
            }
            return temp.data;
        }

//        int size(){ // Time complexity = O(n) , better approach is initializing a variable in the linkedlist class.
//            Node temp = head;
//            int count = 0;
//            while (temp != null){
//                count++;
//                temp = temp.next;
//            }
//            return count;
//        }

        void deleteAt(int idx){
            Node temp = head;
            if (idx == 0) {
                head = head.next; // head = temp.next;
                                  // temp.next = null;
                size--;
                return;
            }
            else if (idx < 0 || idx > size) {
                System.out.println("Wrong Index");
                return;
            }
            for (int i = 1; i <= idx-1; i++){
                temp = temp.next;
            }
            if (idx == size-1){
                tail = temp;
            }
            temp.next = temp.next.next;
            size--;
        }

        void display(){
            Node temp = head;
            while (temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        linkedlist ll = new linkedlist();
        ll.InsertAtEnd(4); // 4
//        ll.display();
        ll.InsertAtEnd(5); // 4 -> 5
//        ll.display();
        ll.InsertAtEnd(12); // 4 -> 5 -> 12
//        ll.display();
        ll.insertAtBeginning(13); // 13 -> 4 -> 5 -> 12
        ll.display();

        ll.insertAt(0,100);
        ll.display();

//        System.out.println(ll.getAt(3));
//
//        System.out.println(ll.size);

        ll.deleteAt(10);
        ll.display();
        System.out.println(ll.tail.data);
        System.out.println(ll.size);

    }
}
