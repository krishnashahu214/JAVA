package HashMap;

import java.security.Key;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeMap;

public class hashMapImplementation {

    public static class MyHashMap <K, V>{ // "K, V" = "Integer, String" OR COMBINATION OF ANY DATA TYPE
        public static final int DEFAULT_CAPACITY = 4; // This is the default capacity which cannot be changed
        public static final float DEFAULT_LOAD_FACTOR = 0.75f; // This is the load factor which decides how many inputs the hashmap can take, and after crossing the threshold value the bucket list size needs to get doubled.

        private class Node { // This is the data type of every node in  the bucket
            K key;
            V value;
            Node (K key, V value) {
                this.value = value;
                this.key = key;
            }
        }
        int n = 0;
        private LinkedList<Node> [] buckets; // This is the overall hashmap

        private void initBuckets(int N) { // In the overall hashmap creating linked list for every bucket
            buckets = new LinkedList[N];
            for (int i = 0; i < N; i++) {
                buckets[i] = new LinkedList<>();
            }
        }

        public MyHashMap () {
            initBuckets(DEFAULT_CAPACITY);
        }

        private int hashFunc (K key) { // It returns the bucket index
            if (key == null) { // Java allows exactly 1 null key
                return 0;
            }
            long hc = key.hashCode();
//            System.out.println((Math.abs(hc)) % buckets.length);
            return (int)(Math.abs(hc)) % buckets.length;//
        }

        private int searchInBucket (LinkedList<Node> currBucket, K key) {
            int index = -1;
            for (Node node : currBucket) {
                index++;
                if (key == null && node.key==null) return index;
                if (node != null && node.key!= null && node.key.equals(key)) {
                    return index;
                }
            }
            return -1;
//            for (int i = 0; i < currBucket.size(); i++) {
//                if (currBucket.get(i).key == key) {
//                    currBucket.get(i).value = value;
//                    return;
//                }
//            }
        }

        private void rehash () { // When the no. of inputs allowed are filled
            LinkedList<Node> oldBuckets[] = buckets;
            initBuckets(oldBuckets.length * 2);
            this.n = 0;
            for (var bucket : oldBuckets) {
                for (var node : bucket) {
                    put(node.key, node.value);
                }
            }
        }


        public int size () {
            return n;
        }

        public void put (K key, V value) {
            int bi = hashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);
            if (ei == -1) {
                n++;
                Node node = new Node(key, value);
                currBucket.add(node);
            }
            else {
                Node currNode = currBucket.get(ei);
                currNode.value = value;
            }

            if (n >= DEFAULT_LOAD_FACTOR * buckets.length) {
                rehash();
            }
        }

        public V remove (K key) {
            int bi = hashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);
            if (ei != -1) {
                n--;
                V val = currBucket.get(ei).value;
                currBucket.remove(ei);
                return val;
            }
            else {
                return null;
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

        public int capacity () {
            return buckets.length;
        }

        public float load () {
            return (n*1.0f)/ buckets.length;
        }

        public void values () { // This function print values of every key
            for (var bucket : buckets) {
                for (var node : bucket) {
                    if (node != null) System.out.print(node.value + ", ");
                }
            }
            System.out.println();
        } // Not necessary to write the if condition

        public void keySet () {
            for (var bucket : buckets) {
                for (var node : bucket) {
                    System.out.print(node.key + ", ");
                }
            }
            System.out.println();
        }

        public void entrySet () {
            for (var bucket : buckets) {
                for (var node : bucket) {
                    System.out.print(node.key + "=" + node.value + ", ");
                }
            }
            System.out.println();
        }

        public boolean containsKey (K key) {
            int bi = hashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);
            return ei != -1;
        }

    }

    static void main(String[] args) {
        MyHashMap<Integer, String> mp = new MyHashMap<>();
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
