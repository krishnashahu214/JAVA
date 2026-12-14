package Queues;

public class dequeImplementationWithArray {

    public static class deque {
        int arr[] = new int[5];
        private int n = arr.length;
        private int f = -1;
        private int r = -1;
        int size = 0;

        void add (int value) throws Exception {
            if (size == n) {
                throw new Exception("Queue is full");
            }
            if (size == 0) {
                f = r = n/2;
                arr[r] = value;
            }
            else {
                if (r == n-1){
                    r = 0;
                    arr[r] = value;
                }
                else {
                    arr[++r] = value;
                }
            }
            size++;
        }

        void addLast (int value) throws Exception {
            if (size == n) {
                throw new Exception("Queue is full");
            }
            if (size == 0) {
                f = r = n/2;
                arr[r] = value;
            }
            else {
                if (r == n-1){
                    r = 0;
                    arr[r] = value;
                }
                else {
                    arr[++r] = value;
                }
            }
            size++;
        }

        void addFirst (int value) throws Exception {
            if (size == n) {
                throw new Exception("Queue is full");
            }
            if (size == 0) {
                f = r = n/2;
                arr[f] = value;
            }
            else {
                if (f == 0){
                    f = n-1;
                    arr[f] = value;
                }
                else {
                    arr[--f] = value;
                }
            }
            size++;
        }

        int remove () throws Exception {
            if (size == 0) {
                throw new Exception("Queue is empty!");
            }
            if (f == n-1) {
                int x = arr[f];
                f = 0;
                size--;
                return x;
            } else {
                int x = arr[f];
                f++;
                size--;
                return x;
            }
        }

        int removeFirst () throws Exception {
            if (size == 0) {
                throw new Exception("Queue is empty!");
            }
            if (f == n-1) {
                int x = arr[f];
                f = 0;
                size--;
                return x;
            } else {
                int x = arr[f];
                f++;
                size--;
                return x;
            }
        }

        int removeLast () throws Exception {
            if (size == 0) {
                throw new Exception("Queue is empty!");
            }
            if (r == 0) {
                int x = arr[r];
                r = n-1;
                size--;
                return x;
            } else {
                int x = arr[r];
                r--;
                size--;
                return x;
            }
        }

        int get () throws Exception {
            if (size == 0) {
                throw new Exception("Queue is empty!");
            }
            return arr[f];
        }

        int getFirst () throws Exception {
            if (size == 0) {
                throw new Exception("Queue is empty!");
            }
            return arr[f];
        }

        int getLast () throws Exception {
            if (size == 0) {
                throw new Exception("Queue is empty!");
            }
            return arr[r];
        }

        boolean removeFirstOccurrence (int val) throws Exception {
//            if (size == 0) {
//                throw new Exception("Queue is empty!");
//            }
//            int i;
//            for (i = f; i < n; i++) {
//                if (arr[i] == val) {
//                   int j = i+1;
//                   while (j < n) {
//                       arr[i++] = arr[j++];
//                   }
//                   j = 1;
//                   arr[n-1] = arr[0];
//                   for (int k = 0; k < f-1; k++) {
//                       arr[k] = arr[j++];
//                   }
//                   size--;
//                   r--;
//                   if (r==-1) {
//                       r = n-1;
//                   }
//                   return true;
//                }
//            }
//            for (int l = 0; l < f; l++) {
//                if (arr[l] == val) {
//                    for (int z = 0; z < f-1; z++) {
//                        int y = z+1;
//                        arr[z] = arr[y];
//                    }
//                    r--;
//                    size--;
//                    return true;
//                }
//            }
//            return false;


            // Better approach
            if (size == 0) {
                throw new Exception("Queue is empty!");
            }
            else if (f <= r) {
                for (int i = f; i <= r; i++) {
                    if (arr[i] == val) {
                        for (int j = i; j < r; j++) {
                            arr[j] = arr[j+1];
                        }
                        size--;
                        r--;
                        return true;
                    }
                }
            }
            else {
                for (int i = f; i < n; i++) {
                    if (arr[i] == val) {
                        for (int j = i; j < n-1; j++) {
                            arr[j] = arr[j+1];
                        }
                        arr[n-1] = arr[0];
                        for (int j = 0; j <  r; j++) {
                            arr[j] = arr[j+1];
                        }
                        size--;
                        r--;
                        return true;
                    }
                }
            }
            return false;
        }

        boolean removeLastOccurrence (int val) throws Exception {
            if (size == 0) {
                throw new Exception("Queue is empty!");
            }
            else if (f <= r) {
                int index = -1;
                for (int i = f; i <= r; i++) {
                    if (arr[i] == val) {
                        index = i;
                    }
                }
                if (index == -1) return false;
                for (int j = index; j < r; j++) {
                    arr[j] = arr[j+1];
                }
                size--;
                r--;
                return true;
            }
            else {
                int index = -1;
                for (int i = f; i < n; i++) {
                    if (arr[i] == val) {
                        index = i;
                    }
                }
                for (int i = 0; i <= r; i++) {
                    if (arr[i] == val) {
                        index = i;
                    }
                }
                if (index == -1) return false;
                else if (index >= f) {
                    for (int j = index; j < n-1; j++) {
                        arr[j] = arr[j+1];
                    }
                    arr[n-1] = arr[0];
                    for (int j = 0; j <= r; j++) {
                        arr[j] = arr[j+1];
                    }
                    size--;
                    r--;
                    return true;
                }
                else {
                    for (int j = index; j < r; j++) {
                        arr[j] = arr[j+1];
                    }
                    r--;
                    size--;
                    return true;
                }
            }
        }

        void printDeque () {
            if (size==0) {
                System.out.println();
            }
            else if (f <= r) {
                for (int i = f; i <= r; i++) {
                    System.out.print(arr[i] + " ");
                }
                System.out.println();
            }
            else {
                for (int i = f; i <= n-1; i++) {
                    System.out.print(arr[i] + " ");
                }
                for (int i = 0; i <= r; i++) {
                    System.out.print(arr[i] + " ");
                }
                System.out.println();
            }
        }
    }

    static void main(String[] args) throws Exception {
        deque dq = new deque();
        dq.add(1);
        dq.add(2);
//        dq.add(3);
        dq.add(1);
//        dq.add(4);
//        dq.removeFirstOccurrence(1);
        dq.addLast(5);
        dq.addLast(1);
//        System.out.println(dq.f);
//        dq.printDeque();
//        dq.removeFirstOccurrence(5);
//        dq.removeLastOccurrence(1);
//        dq.removeLastOccurrence(1);
        dq.printDeque();
        System.out.println(dq.get());
        System.out.println(dq.getFirst());
        System.out.println(dq.getLast());

        for (int i = 0 ; i < dq.n; i++) {
            System.out.print(dq.arr[i] + " ");
        }

    }
}
