package Stack;

import java.util.Stack;

public class Infix {

    static int infix(String str) {
        Stack <Integer> value = new Stack<>();
        Stack <Character> op = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char a = str.charAt(i);
            int ascii = (int)a;
            // '0' -> 48 and '9' -> 57
            if (a <= 57 && a >= 48) {
                value.push(ascii-48);
            }
            else if (op.isEmpty()) op.push(a);
            else {
                if (a == '-' || a == '+') {
                    // work
                    int value2 = value.pop();
                    int value1 = value.pop();
                    if (op.peek() == '-') value.push(value1 - value2);
                    else if (op.peek() == '+') value.push(value1 + value2);
                    else if (op.peek() == '*') value.push(value1 * value2);
                    else value.push(value1 / value2);
                    op.pop();
                    // push
                    op.push(a);
                }
                else if (a == '*' || a == '/'){
                    if (op.peek() == '*' || op.peek() == '/') {
                        // work
                        int value2 = value.pop();
                        int value1 = value.pop();
                        if (op.peek() == '-') value.push(value1 - value2);
                        else if (op.peek() == '+') value.push(value1 + value2);
                        else if (op.peek() == '*') value.push(value1 * value2);
                        else value.push(value1 / value2);
                        op.pop();
                        // push
                        op.push(a);
                    }
                    else op.push(a);
                }
            }
        }
        while (value.size() > 1) {
            // work
            int value2 = value.pop();
            int value1 = value.pop();
            if (op.peek() == '-') value.push(value1 - value2);
            else if (op.peek() == '+') value.push(value1 + value2);
            else if (op.peek() == '*') value.push(value1 * value2);
            else value.push(value1 / value2);
            op.pop();
        }
        return value.peek();
    }

    static int infixWithBrackets(String str) {// 9-(5+3)*4/6
        Stack<Integer> val = new Stack<>();
        Stack<Character> op = new Stack<>();
        int n = str.length();
        
        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            int ascii = (int) ch;
            if (ascii >= 48 && ascii <= 57) {
                val.push(ascii - 48);
            }
            else if (op.isEmpty() || op.peek() == '(' || ch == '(') {
                op.push(ch);
            }
            else if (ch == ')') {
                while (op.peek() != '(') {
                    int v2 = val.pop();
                    int v1 = val.pop();
                    if (op.peek() == '+') val.push(v1+v2);
                    else if (op.peek() == '-') val.push(v1-v2);
                    else if (op.peek() == '*') val.push(v1*v2);
                    else val.push(v1/v2);
                    op.pop();
                }
                op.pop();
            }
            else {
                if (ch == '+' || ch == '-') {
                    // work
                    int v2 = val.pop();
                    int v1 = val.pop();
                    if (op.peek() == '-') val.push(v1-v2);
                    else if (op.peek() == '*') val.push(v1*v2);
                    else if (op.peek() == '/') val.push(v1/v2);
                    else val.push(v1+v2);
                    op.pop();
                    // push
                    op.push(ch);
                }
                else {
                    if (op.peek() == '*' || op.peek() == '/') {
                        // work
                        int v2 = val.pop();
                        int v1 = val.pop();
                        if (op.peek() == '*') val.push(v1*v2);
                        else val.push(v1/v2);
                        op.pop();
                        // push
                        op.push(ch);
                    }
                    else op.push(ch);
                }
            }
        }
        while (val.size() > 1) {
            // work
            int v2 = val.pop();
            int v1 = val.pop();
            if (op.peek() == '-') val.push(v1-v2);
            else if (op.peek() == '*') val.push(v1*v2);
            else if (op.peek() == '/') val.push(v1/v2);
            else val.push(v1+v2);
            op.pop();
        }
        return val.peek();
    }

    static void main(String[] args) {
        String infix = "9-5+3*4/6"; // "9-(5+3*7/4)*4/6" (OPTIONAL)
        int ans = infix(infix);
        System.out.println(ans); // 6

        String infix2 = "9-(5+3)*4/6";
        int ans2 = infixWithBrackets(infix2);
        System.out.println(ans2); // 4
    }
}
