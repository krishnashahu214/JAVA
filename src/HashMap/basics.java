package HashMap;
import java.util.HashMap;
import java.util.Map;

public class basics {

//    static void HashMap

    static void main(String[] args) {
        // Syntax
        Map<String, Integer> mp = new HashMap<>(); // OR HashMap<String, Integer> mp = new HashMap<>();
        // Adding Elements
        mp.put("Aryan", 24);
        mp.put("Akash",21);
        mp.put("Lav", 17);
        mp.put("Rishika", 19);
        mp.put("Harry", 18);
        // Getting value of a key from the HashMap
        System.out.println(mp.get("Aryan"));
        // Changing value of a key in the HashMap
        mp.put("Aryan", 25);
        // Removing a pair from the HashMap
        int ans = mp.remove("Aryan");
        System.out.println(ans);
        // Checking if a key is in the HashMap
        System.out.println(mp.containsKey("Aryan"));
        // Adding a new entry only if the new key doesn't exist already
        mp.putIfAbsent("Krishna", 21);
        // Get all keys in the Hashmap
        System.out.println(mp.keySet());
        // Get all values in the HashMap
        System.out.println(mp.values());
        // Get all entries in the HashMap
        System.out.println(mp.entrySet());
        // Traversing all entries of Hashmap - multiple methods
        for (String key : mp.keySet()) {
            System.out.printf("Age of %s is %d\n", key, mp.get(key));
        }
        System.out.println();
        for (Map.Entry<String, Integer> e : mp.entrySet()) {
            System.out.printf("Age of %s is %d\n", e.getKey(), e.getValue());
        }
        System.out.println();
        for (var e : mp.entrySet()) {
            System.out.printf("Age of %s is %d\n", e.getKey(), e.getValue());
        }


        System.out.println(mp.get("nehaanshu"));
    }
}
