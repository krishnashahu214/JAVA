package HashSet;

import java.util.HashSet;

public class basics {
    static void main(String[] args) {
        HashSet <String> st = new HashSet<>();
        st.add("Krishna");
        st.add("Aryan");
        System.out.println(st); // [Krishna, Aryan]
        System.out.println(st.contains("Krishna")); // true
        System.out.println(st.size()); // 2
        System.out.println(st.remove("Krishna")); // true
        System.out.println(st.size()); // 1
        System.out.println(st); // [Aryan]
        System.out.println(st.contains("Krishna")); // false
        for (String str : st) {
            System.out.println(str); // Aryan
        }
        System.out.println("Krishna"); // Krishna
    }
}
