package Stack;
import java.util.Stack;

class Prefix {

    static String infixToPrefix (String str) { // 9-(5+3*7/4)*4/6
        Stack <String> val = new Stack <> ();
        Stack <Character> op = new Stack <> ();
        int n = str.length();

        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            int ascii = (int) ch;
            if ( ascii >= 48 && ascii <= 57) {
                val.push(ch+"");
            }
            else if (op.isEmpty() || op.peek() == '(' || ch == '(') {
                op.push(ch);
            }
            else if (ch == ')') {
                while (op.peek() != '(') {
                    String a = "";
                    a += val.pop();
                    String b = "";
                    b += val.pop();
                    char x = op.pop();
                    String ans = x + b + a;
                    val.push(ans);
                }
                op.pop();
            }
            else {
                if (ch == '+' || ch == '-') {
                    String a ="";
                    a += val.pop();
                    String b ="";
                    b += val.pop();
                    char x = op.pop();
                    String ans = x + b + a;
                    val.push(ans);
                    op.push(ch);
                }
                else {
                    if (op.peek() == '*' || op.peek() == '/') {
                        String a ="";
                        a += val.pop();
                        String b ="";
                        b += val.pop();
                        char x = op.pop();
                        String ans = x + b + a;
                        val.push(ans);
                        op.push(ch);
                    }
                    else {
                        op.push(ch);
                    }
                }
            }

        }
        while (val.size() > 1) {
            String a ="";
            a += val.pop();
            String b ="";
            b += val.pop();
            String ans = "";
            if (!op.isEmpty()) {
                char x = op.pop();
                ans = x + b + a;
            }
            else ans = b + a;
            val.push(ans);
        }
        return val.peek();

    }

    static int prefixEvaluation (String prefix) {
        int n = prefix.length();
        Stack<Integer> st = new Stack<>();

        for (int i = n-1; i >= 0; i--) {
            char ch = prefix.charAt(i);
            int ascii = (int) ch;
            if (ascii >= 48 && ascii <= 57) {
                st.push(ascii-48);
            }
            else {
                int v1 = st.pop();
                int v2 = st.pop();
                if (ch == '+') st.push(v1+v2);
                else if (ch == '-') st.push(v1-v2);
                else if (ch == '*') st.push(v1*v2);
                else st.push(v1/v2);
            }
        }
        return st.peek();
    }

    static String prefixToPostfix (String prefix) {
        int n = prefix.length();
        Stack <String> st = new Stack<>();

        for (int i = n-1; i >= 0; i--) {
            char ch = prefix.charAt(i);
            int ascii = (int) ch;
            if (ascii >= 48 && ascii <= 57) {
                st.push(ch+"");
            }
            else {
                String v1 = st.pop();
                String v2 = st.pop();
                // v1 v2 op // op stands for operation, v1 stands for value 1, v2 stands for value 2
                String ans = v1 + v2 + ch;
                st.push(ans);
            }
        }
        return st.peek();
    }

    static String prefixToInfix (String prefix) {
        int n = prefix.length();
        Stack <String> st = new Stack<>();

        for (int i = n-1; i >= 0; i--) {
            char ch = prefix.charAt(i);
            int ascii = (int) ch;
            if (ascii >= 48 && ascii <= 57) {
                st.push(ch+"");
            }
            else {
                String v1 = st.pop();
                String v2 = st.pop();
                char op = ch;
                // (v1 op v2) // op stands for operation, v1 stands for value 1, v2 stands for value 2
                String ans = '(' + v1 + op + v2 + ')';
                st.push(ans);
            }
        }
        return st.peek();
    }

    public static void main (String [] args) {
        String infix = "9-(5+3)*4/6"; // "9-(5+3*7/4)*4/6" (OPTIONAL)
        System.out.println(infix); // 9-(5+3)*4/6
        String prefix = infixToPrefix(infix);
        System.out.println(prefix); // -9/*+5346

        int ans = prefixEvaluation(prefix);
        System.out.println(ans); // 4

        String postfix = prefixToPostfix(prefix);
        System.out.println(postfix); // 953+4*6/-

        String infixR = prefixToInfix(prefix);
        System.out.println(infixR); // (9-(((5+3)*4)/6))
    }


}
