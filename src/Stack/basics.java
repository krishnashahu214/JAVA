package Stack;
import java.util.Stack;

public class basics {
    static void main(String[] args) {

        Stack <Integer> st = new Stack <> ();
        st.push(1);
        st.push(4);
        st.push(6);
        st.push(8);
        st.push(10);
        st.push(9);

        System.out.println("Size is :" + st.size());
        System.out.println(st.peek());
        st.pop();
        System.out.println(st.peek());
//        st.pop();
//        System.out.println(st.peek());
//        st.pop();
//        System.out.println(st.peek());
//        st.pop();
//        System.out.println(st.peek());
//        st.pop();
//        System.out.println(st.peek());

        System.out.println("Size is :" + st.size());
    }
}
