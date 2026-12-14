package Stack;

public class StackImplementationLinkedList {

    public static class Node {
        int val;
        Node next;
        Node (int val) {
            this.val = val;
        }
    }

    public static class stack {
        private Node head = null;
        private int size = 0;

        void push (int val) {
            Node temp = new Node(val);
//            if (head == null) {
//                head = temp;
//                size++;
//                return;
//            }
            temp.next = head;
            head = temp;
            size++;
        }

        int pop () {
            if (head == null) {
                System.out.println("Stack is Empty!");
                return -1;
            }
            int ans = head.val;
            head = head.next;
            size--;
            return ans;
        }

        int peek () {
            if (head == null) {
                System.out.println("Stack is Empty!");
                return -1;
            }
            return head.val;
        }

        int size () { // Getter
            return size;
        }

        boolean isEmpty () {
            return (size == 0); // return (head == null);
        }

        void displayReverse () {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        private void displayRecursion (Node head){
            if (head == null) return;
            displayRecursion(head.next);
            System.out.print(head.val + " ");
        }
        void display () {
            displayRecursion(head);
            System.out.println();
        }
    }


    static void main(String[] args) {

        stack st = new stack();
        st.pop();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        st.push(6);
        st.push(7);
//        System.out.println(st.pop());
//        st.pop();
//        st.pop();
//        st.pop();
//        st.pop();
//        st.pop();
        st.display();
        System.out.println(st.peek());

        st.pop();
        st.pop();
        st.pop();
        st.pop();
        st.display();

        System.out.println(st.size());
        System.out.println(st.isEmpty());
        System.out.println(st.pop());
        System.out.println(st.isEmpty());

    }
}
