package Queues;

public class queueImplementationWithArray {

    public static class queue {
        private int arr [] = new int [50];
        private int f = -1; // Front
        private int r = -1; // Rear
        int size = 0;

        void add (int val) {
            if (r == arr.length) { // Use this method, the below method can also be used but sir implemented this method
                System.out.println("Queue is full!");
                return;
            }
            if (f==-1) {
                f = r = 0;
            }
            arr[r++] = val;
            size++;
//            if (r== arr.length) { // Not to use this instead use the above method
//                int brr []= new int [arr.length*2];
//                for (int i = 0;i < arr.length; i++) {
//                    brr[i] = arr[i];
//                }
//                arr = brr;
//            }
        }

        int remove () {
            if (f >= r) { // size == 0 <- should use this
                System.out.println("Queue is empty!");
                return -1;
            }
            size--;
            return arr[f++];
        }

        int peek () {
            if (f==-1) { // size == 0 <- should use this
                System.out.println("Queue is empty!");
                return -1;
            }
            return arr[f];
        }

        boolean isEmpty () {
            return (size == 0);
        }

        void displayQueue () {
            int temp = f;
            if (f >= r) { // size == 0 <- should use this
                System.out.println("Queue is empty!");
                return;
            }
            while (f!=r) {
                System.out.print(arr[f++]+" ");
            }
            System.out.println();
            f = temp;
        }

    }

    public static class queueSir {
        private int f = -1;
        private int r = -1;
        int size = 0;
        private int arr[] = new int [50];

        void add (int val) {
            if (r >= arr.length) {
                System.out.println("Queue is full!");
                return;
            }
            if (f == -1) {
                f = r = 0;
                arr[r] = val;
            }
            else {
                arr[++r] = val;
            }
            size++;
        }

        int remove () {
            if (size <= 0) {
                System.out.println("Queue is empty!");
                return -1;
            }
            else {
                size--;
                return arr[f++];
            }
        }

        int peek () {
            if (size <= 0) {
                System.out.println("Queue is empty");
                return -1;
            }
            else {
                return arr[f];
            }
        }

        boolean isEmpty () {
            return size == 0;
        }

        void displayQueue () {
            if (size <= 0) {
                System.out.println("Queue is empty!");
            }
            else {
//                System.out.print("[");
                for (int i = f; i <= r; i++) {
                    System.out.print(arr[i]+" ");
                }
                System.out.println();// System.out.println(arr[r]+"]");
            }
        }
    }

    static void main(String[] args) {
        queueSir q = new queueSir();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
//        q.remove();
//        q.remove();
//        q.remove();
//        q.remove();
//        q.remove();
//        q.remove();
        q.displayQueue(); // 1 2 3 4 5
        System.out.println(q.peek()); // 1
        System.out.println(q.remove()); // 1
        q.displayQueue(); // 2 3 4 5
        System.out.println(q.size); // 4
        System.out.println(q.peek()); // 2
        System.out.println(q.isEmpty()); // false
    }
}
