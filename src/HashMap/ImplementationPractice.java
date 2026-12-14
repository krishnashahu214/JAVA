package HashMap;

import java.util.LinkedList;

public class ImplementationPractice {

    public static class myHashMap <K, V> {
        public static final int DEFAULT_CAPACITY = 4;
        public static final float DEFAULT_LOAD_FACTOR = 0.75f;

        private class Node {
            K key;
            V value;
            Node (K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        int n = 0;
        LinkedList<Node> buckets [];

        private void initBuckets (int N) {
            buckets = new LinkedList[N];
            for (int i = 0; i < N; i++) {
                buckets[i] = new LinkedList<>();
            }
        }

        myHashMap(){
            initBuckets(DEFAULT_CAPACITY);
        }

        private int searchInBucket (LinkedList<Node> currBucket, K key) {
            int index = -1;
            for (Node node : currBucket) {
                index++;
                if (key==null && node.key==null) return index;
                if (node!=null && node.key!=null && node.key.equals(key)) return index;
            }
            return -1;
        }

        private int hashFunc (K key) {
            if (key == null) return 0;
            long hc = key.hashCode();
            return (key.hashCode() & 0x7FFFFFFF) % buckets.length;
        }

        private void rehash () {
            LinkedList<Node> oldBuckets [] = buckets;
            initBuckets(oldBuckets.length*2);
            this.n = 0;
            for (var bucket : oldBuckets) {
                for (var node : bucket) {
                    put(node.key, node.value);
                }
            }
        }


        public void put (K key, V value) {
            int bi = hashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);
            if (ei == -1) {
                Node node = new Node(key, value);
                currBucket.add(node);
                n++;
            }
            else {
                Node currNode = currBucket.get(ei);
                currNode.value = value;
            }

            if (n >= buckets.length * DEFAULT_LOAD_FACTOR) {
                rehash();
            }
        }

        public V get (K key) {
            int bi = hashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);
            if (ei != -1) {
                return currBucket.get(ei).value;
            }
            else {
                return null;
            }
        }

        public V remove (K key) {
            int bi = hashFunc(key);
            LinkedList <Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);
            if (ei != -1) {
                n--;
                V val = currBucket.get(ei).value;
                currBucket.remove(ei);
                return val;
            }
            else return null;
        }

        public int size () {
            return n;
        }

        public boolean containsKey (K key) {
            int bi = hashFunc(key);
            LinkedList<Node> currBucket = buckets [bi];
            int ei = searchInBucket(currBucket, key);
            return ei != -1;
        }

        public void values () {
            for (var bucket : buckets) {
                for (var node : bucket) {
                    System.out.print(node.value+", ");
                }
            }
            System.out.println();
        }

        public void keySet () {
            for (var bucket : buckets) {
                for (var node : bucket) {
                    System.out.print(node.key+", ");
                }
            }
            System.out.println();
        }

        public void entrySet () {
            for (var bucket : buckets) {
                for (var node : bucket) {
                    System.out.print(node.key+"="+node.value+", ");
                }
            }
            System.out.println();
        }

        private float load () {
            return (float)n/buckets.length; // n*1.0f/buckets.length
        }

        private int capacityOfValues () {
            return (int) (buckets.length*DEFAULT_LOAD_FACTOR);
        }

        private int capacity () {
            return buckets.length;
        }
    }


    static void main(String[] args) {
        myHashMap<Integer, String> mp = new myHashMap<>();
        mp.put(1, "Krishna");
        mp.put(null, "Aryan");
        mp.put(2, "Saksham");
        mp.put(3, "Krishna");
        mp.put(4, "Aryan");
        mp.put(5, "Saksham");
        mp.put(Integer.MIN_VALUE, "test");

        System.out.println(mp.get(1)); // Krishna
        System.out.println(mp.get(2)); // Saksham
        System.out.println(mp.get(3)); // Krishna
        System.out.println(mp.get(4)); // Aryan
        System.out.println(mp.get(5)); // Saksham
        System.out.println(mp.get(null)); // Aryan
        System.out.println(mp.get(Integer.MIN_VALUE)); // test
        System.out.println(mp.capacity()); // 16
        System.out.println(mp.load()); // 0.4375

        System.out.println(mp.remove(5)); // Saksham
        System.out.println(mp.remove(4)); // Aryan
        System.out.println(mp.remove(3)); // Krishna
        System.out.println(mp.remove(2)); // Saksham
        System.out.println(mp.remove(1)); // Krishna
        System.out.println(mp.capacity()); // 16
        System.out.println(mp.load()); // 0.125
        mp.values(); // Aryan, Saksham, Krishna, Aryan, Saksham, // Aryan, test,
        mp.keySet(); // 1, 2, 3, 4, 5, // null, -2147483648,
        mp.entrySet(); // 1=Aryan, 2=Saksham, 3=Krishna, 4=Aryan, 5=Saksham, // null=Aryan, -2147483648=test,
        System.out.println(mp.containsKey(6)); // true // false

    }
}
