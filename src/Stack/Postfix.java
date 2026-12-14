package Stack;

import java.util.Stack;

public class Postfix {

    static String infixToPostfix (String str) { // 9-(5+3*7/4)*4/6
        Stack<String> val = new Stack <> ();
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
                    String ans =  b + a + x;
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
                    String ans = b + a + x;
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
                        String ans = b + a + x;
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
                ans = b + a + x;
            }
            else ans = b + a;
            val.push(ans);
        }
        return val.peek();

    }

    static int postfixEvaluation (String postfix) {
        int n = postfix.length();
        Stack <Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            char a = postfix.charAt(i);
            int ascii = (int) a;
            if (ascii >= 48 && ascii <= 57) {
                st.push(ascii-48);
            }
            else {
                int v2 = st.pop();
                int v1 = st.pop();
                if (a == '/') st.push(v1/v2);
                else if (a == '*') st.push(v1*v2);
                else if (a == '-') st.push(v1-v2);
                else st.push(v1+v2);
            }
        }
        return st.peek();
    }

    static String postfixToPrefix (String postfix) {
        int n = postfix.length();
        Stack <String> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            char ch = postfix.charAt(i);
            int ascii = (int) ch;
            if (ascii >= 48 && ascii <= 57) {
                st.push(ch+"");
            }
            else {
                String v2 = st.pop();
                String v1 = st.pop();
                // op v1 v2 // // op stands for operation, v1 stands for value 1, v2 stands for value 2
                String ans = ch + v1 + v2;
                st.push(ans);
            }
        }
        return st.peek();
    }

    static String postfixToInfix (String postfix) {
        int n = postfix.length();
        Stack <String> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            char ch = postfix.charAt(i);
            int ascii = (int) ch;
            if (ascii >= 48 && ascii <= 57) {
                st.push(ch+"");
            }
            else {
                String v2 = st.pop();
                String v1 = st.pop();
                char op = ch;
                // (v1 op v2) // op stands for operation, v1 stands for value 1, v2 stands for value 2
                String ans = '(' + v1 + op + v2 + ')';
                st.push(ans);
            }
        }
        return st.peek();
    }

    static void main(String[] args) {
        String infix = "9-(5+3)*4/6"; // "9-(5+3*7/4)*4/6" (OPTIONAL)
        System.out.println(infix); // 9-(5+3)*4/6
        String postfix = infixToPostfix(infix);
        System.out.println(postfix); // 953+4*6/-

        int ans = postfixEvaluation(postfix);
        System.out.println(ans); // 4

        String prefix = postfixToPrefix(postfix);
        System.out.println(prefix); // -9/*+5346

        String infixR = postfixToInfix(postfix);
        System.out.println(infixR); // (9-(((5+3)*4)/6))
    }
}
