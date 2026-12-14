package Stack;

public class StackImplementationArray {

    public static class stack {
        private int idx = 0;
        private int arr[] = new int[5];

        void push(int val) {
//            if (idx == arr.length-1) { // No need to do this thing, go simple try the method implemented down
//                int brr [] = new int [arr.length * 2];
//                for (int l = 0; l < arr.length; l++) {
//                    brr[l] = arr[l];
//                }
//                arr = brr;
//            }
            if (isFull()) {
                System.out.println("Stack is FULL !");
                return;
            }
            arr[idx++] = val;
        }

        int pop () {
            if (idx == 0) {
                System.out.println("Stack Underflow");
                return -1;
            }
            arr[idx-1] = 0;
            return arr[--idx];
        }

        int peek () {
            return arr[idx-1];
        }

        void display (){
            for (int j = 0; j < idx; j++) {
                System.out.print(arr[j] + " ");
            }
            System.out.println();
        }

        int size () {
            return idx;
        }

        boolean isEmpty () {
            if (idx == 0) return true;
            // if (size() == 0) return true;
            else return false;
        }

        boolean isFull () {
            if (idx == arr.length) return true;
            else return false;
        }

        int capacity () {
            return arr.length;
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
        System.out.println(st.pop());
        st.pop();
        st.pop();
        st.pop();
        System.out.println(st.peek());


        st.display();
        System.out.println(st.size());
        System.out.println(st.isEmpty());
        System.out.println(st.pop());
        System.out.println(st.isEmpty());

        System.out.println(st.capacity());
    }
}
