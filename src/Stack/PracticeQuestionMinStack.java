package Stack;
import java.util.Stack;

public class PracticeQuestionMinStack {

    // APPROACH 1 which uses an extra stack. // LeetCode question no. 155. Min Stack
    static class MinStack {
     Stack <Integer> st = new Stack<>();
     Stack <Integer> min = new Stack<>();
     public MinStack() {

     }

     public void push(int value) {
         if (st.isEmpty() || min.peek() >= value) {
             min.push(value);
             st.push(value);
         }
         else {
             st.push(value);
         }
     }

     public void pop() {
         if ((int) st.peek() == (int) min.peek()) {
             min.pop();
         }
         st.pop();
     }

     public int top() {
         return st.peek();
     }

     public int getMin() {
         return min.peek();
     }
 }

    // APPROACH 2 which does not use any extra space. // LeetCode question no. 155. Min Stack
    static class MinStack2 {
        Stack <Long> st = new Stack <>();
        long min = 0;

        public MinStack2() {

        }

        public void push(int value) {
            long x = value;
            if (st.isEmpty()) {
                min = x;
                st.push(x);
            }
            else {
                if (x < min) {
                    st.push(2*x - min);
                    min = x;
                }
                else {
                    st.push(x);
                }
            }
        }

        public void pop() {
            if (st.peek() >= min) {
                st.pop();
            }
            else  {
                long old = 2*min - st.peek();
                min = old;
                st.pop();
            }
        }

        public int top() {
            if (st.peek() < min) return (int)min;
            // long q = st.peek();
            return (int)(long)st.peek();
        }

        public int getMin() {
            return (int)min;
        }
    }

    static void main(String[] args) {
        MinStack obj = new MinStack();
        obj.push(0);
        obj.pop();
        int param_3 = obj.top();
        int param_4 = obj.getMin();
    }
}
