package Strings;

public class InterningImmutability {
    static void main(String[] args) {
        String s = "Hello";
        String x = "Hello";
        x = "Mello";
        System.out.println(x); // Mello
        // String s points to "Hello" in heap memory and also x points
        // to the same "Hello". But when we write x = "Mello" x starts
        // pointing to the new String "Mello". 'x' dpes not replace H
        // with M it just creates a new string "Mello" and starts pointing
        // towards it. This is known as Interning.

        /// We cannot change the content of the String. This is known as immutability.


    }
}
