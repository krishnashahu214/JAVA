package Queues;

public class queueImplementationWithCircularArray {

    public static class queue {
        private int f = -1;
        private int r = -1;
        int size = 0;
        private int arr[] = new int [5];
        private int n = arr.length;

        void add (int value) {
            if (size == n) {
                System.out.print("Queue is full!");
                return;
            }
            else{
                if (f == -1) {
                    f = r = 0;
                    arr[r] = value;
                }
                else if (r == n-1) {
                    r = 0;
                    arr[r] = value;
                }
                else {
                    arr[++r] = value;
                }
            }
            size++;
        }

        int remove () {
            if (size == 0) {
                System.out.print("Queue is empty!");
                return -1;
            } else if (f == n) {
                f = 0;
                size--;
                return arr[f++];
            } else {
                size--;
                return arr[f++];
            }
        }

        int peek () {
            if (size == 0) {
                System.out.print("Queue is empty!");
                return -1;
            }
            return arr[f];
        }

        boolean isEmpty () {
            return size == 0;
        }

        void printQueue () {
            if (r < f) {
                for (int i = f; i < n; i++) {
                    System.out.print(arr[i] + " ");
                }
                for (int i = 0; i <= r; i++) {
                    System.out.print(arr[i] + " ");
                }
                System.out.println();
            }
            else {
                for (int i = f; i <= r; i++) {
                    System.out.print(arr[i] + " ");
                }
                System.out.println();
            }
        }
    }

    public static class queueSir {
        private int f = -1;
        private int r = -1;
        int size = 0;
        int arr [] = new int [5];

        public void add (int value) throws Exception{
            if (size == arr.length) {
                throw new Exception("Queue is full!"); // Gives error
            }
            else if (size == 0) {
                f = r = 0;
                arr[0] = value;
                size++;
            }
            else if (r < arr.length-1) {
                arr[++r] = value;
                size++;
            }
            else if (r == arr.length-1) {
                r = 0;
                arr[r] = value;
                size++;
            }
        }

        public int remove () throws Exception{
            if (size == 0) {
                throw new Exception("Queue is empty!");
            }
            else {
                int val = arr[f];
                if (f == arr.length-1) f = 0;
                else f++;
                size--;
                return val;
            }
        }

        public int peek () throws Exception{
            if (size == 0) {
                throw new Exception("Queue is empty!");
            }
            else return arr[f];
        }

        public boolean isEmpty (){
            if (size == 0) return true;
            else return false;
        }

        public void display () {
            if (size == 0) {
                System.out.println("Queue is empty");
                return;
            }
            else if (f <= r){
                for (int i = f; i <= r; i++) {
                    System.out.print(arr[i] + " ");
                }
            }
            else {
                for (int i = f; i < arr.length; i++) {
                    System.out.print(arr[i] + " ");
                }
                for (int i = 0; i <= r; i++) {
                    System.out.print(arr[i] + " ");
                }
                System.out.println();
            }

        }
    }

    static void main(String[] args) throws Exception{
        queue q = new queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.remove();
        q.remove();
        q.add(6);
        q.add(7);
        q.add(8);

        q.printQueue();
        System.out.println(q.peek());





        queueSir q2 = new queueSir();
        q2.add(1);
        q2.add(2);
        q2.add(3);
        q2.add(4);
        q2.add(5);
        q2.remove();
        q2.remove();
        q2.add(6);
        q2.add(7);
        q2.add(8);

        System.out.println(q2.peek());
        q2.display();

        for (int i = 0; i < q2.arr.length; i++) {
            System.out.print(q2.arr[i] + " ");
        }
    }
}
