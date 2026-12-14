package JustPractice;
import java.util.*;

public class Session1 {

    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        String initial = "";
        for (int i = 0; i < n; i++) {
            initial += "()";
        }

        ans.add(initial);

        for (int i = 1; i < n*2-1; i+=2) {
            String temp = "";
            if (initial.charAt(i) == ')') temp += initial.substring(0,i) + '(';
            else temp += initial.substring(0,i) + ')';
            for (int j = i+1; j < n*2-1; j+=2) {
                String temp2 = "";
                if (initial.charAt(j) == ')') temp2 += temp + '(' + initial.substring(j+1);
                else temp2 += temp + ')' + initial.substring(j+1);
                ans.add(temp2);
            }
        }

        int st = 1, end = n*2-2;
        while (st < end) {
            String temp = "";
            if (initial.charAt(st) == '(') {
                temp += initial.substring(0,st) + ')' + initial.substring(st+1, end) + '(' + initial.substring(end+1);
            }
            else {
                temp += initial.substring(0,st) + '(' + initial.substring(st+1, end) + ')' + initial.substring(end+1);
            }
            ans.add(temp);
            st += 2;
            end -= 2;
        }

        return ans;
    } // LeetCode question no. 22. Generate Parentheses // Gives right answer just the sequence in not correct
    // OUTPUT   :- ["()()()","(())()","(())","()(())","((()))"]
    // EXPECTED :- ["((()))","(()())","(())()","()(())","()()()"]

    static void generate (String curr, List<String>ans, int open, int close, int n) {
        if (curr.length() == n*2) {
            ans.add(curr);
            return;
        }

        if (open < n) {
            generate (curr + '(', ans, open+1, close, n);
        }

        if (close < open) {
            generate (curr + ')', ans, open, close+1, n);
        }
    }

    public List<String> generateParenthesisBetterApproach(int n) {
        String initial = "";
        List<String> ans = new ArrayList<>();
        generate(initial, ans, 0, 0, n);
        return ans;
    } // Better and easy
}
