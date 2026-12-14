package Stack;
import java.util.Stack;

public class StackUnderflowStackOverflow {
    static void main(String[] args) {
        Stack <Integer> st = new Stack<>();


//        st.pop(); // Stack Underflow
        /*
        Exception in thread "main" java.util.EmptyStackException
	    at java.base/java.util.Stack.peek(Stack.java:103)
	    at java.base/java.util.Stack.pop(Stack.java:85)
	    at Stack.StackUnderflowStackOverflow.main(StackUnderflowStackOverflow.java:9)
        */

        while (true) {
            st.push(1); // This is not possible because it will fill up the stack until the memory of the laptop is full
        }
    }
}
