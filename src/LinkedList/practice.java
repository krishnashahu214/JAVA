package LinkedList;

class practice {

    public static class Node {
        int data;
        Node next;
        Node (int data){
            this.data = data;
        }
    }

    public static class Linkedlist {
        Node head = null;
        Node tail = null;
        int size = 0;

        int getAt (int index) {
            Node temp = head;
            for (int i = 0; i < index; i++){
                temp = temp.next;
            }
            return temp.data;
        }

        int getAtHead (){
            return head.data;
        }

        int getAtTail () {
            return tail.data;
        }

        void insertAtHead (int data){
            Node a = new Node(data);
            if (head == null) {
                head = a;
                tail = a;
            }
            else {
                a.next = head;
                head = a;
            }
            size++;

        }

        void insertAtTail (int data) {
            Node a = new Node (data);
            if (head == null){
                head = a;
                tail = a;
            }
            else {
                tail.next = a;
                tail = a;
            }
            size++;
        }

        void insertAt (int data, int index) {
            if (index == 0){
                insertAtHead(data);
                return;
            }
            if (index == size){
                insertAtTail(data);
                return;
            }
            Node a = new Node (data);
            Node temp = head;
            for (int i = 0; i < index-1; i++){
                temp = temp.next;
            }
            a.next = temp.next;
            temp.next = a;
            size++;
        }

        void deleteAt (int index) {
            Node temp = head;
            for (int i = 0; i < index-1; i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
            size--;
        }

        void deleteAtHead (){
            head = head.next;
        }

        void deleteAtTail (){
            Node temp = head;
            while (temp.next != tail){
                temp = temp.next;
            }
            temp.next = null;
            size--;
        }

        void display () {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }


    static void main(String[] args) {
        Linkedlist ll = new Linkedlist();

        ll.insertAtHead(1);
        ll.display();

//        System.out.println(ll.tail.data);

        ll.insertAtTail(4);
        ll.display();

        ll.insertAt(3,1);
        ll.display();
        ll.insertAt(9,0);
        ll.display();
        ll.insertAt(7, 4);
        ll.display();

        System.out.println(ll.getAt(2));
        System.out.println(ll.getAtHead());
        System.out.println(ll.getAtTail());

        ll.deleteAtHead();
        ll.deleteAtTail();
        ll.deleteAt(1);
        ll.display();


    }
}