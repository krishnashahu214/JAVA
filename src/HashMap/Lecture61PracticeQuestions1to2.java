package HashMap;

import java.util.HashMap;
import java.util.HashSet;

public class Lecture61PracticeQuestions1to2 {

    static HashMap<Character, Integer> makeFreqMap(String str) {
        HashMap<Character, Integer> mp = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            Character ch = str.charAt(i);
            if (!mp.containsKey(ch)) {
                mp.put(ch, 1);
            }
            else {
                int currFreq = mp.get(ch);
                mp.put(ch, currFreq+1);
            }
        }
        return mp;
    }

    static boolean question1 (String st1, String st2) {
        if (st1.length() != st2.length()) return false;
        HashMap<Character, Integer> mp = new HashMap<>();
        for (int i = 0; i < st1.length(); i++) {
            Character ch = st1.charAt(i);
            if (mp.containsKey(ch)) {
                int l = mp.get(ch);
                mp.put(ch, l + 1);
            }
            else {
                mp.put(ch, 1);
            }
        }
        for (int i = 0; i < st2.length(); i++) {
            Character ch = st2.charAt(i);
            if (mp.containsKey(ch)){
                if (mp.get(ch) > 1) {
                    int l = mp.get(ch);
                    mp.put(ch, l - 1);
                } else {
                    mp.remove(ch);
                }
            }
        }
        return mp.isEmpty();
    } // LeetCode Q no. 242. Valid Anagram

    static boolean question1MAM (String s, String t) {
        if (s.length() != t.length()) return false;
        HashMap<Character, Integer> mp1 = makeFreqMap(s);
        HashMap<Character, Integer> mp2 = makeFreqMap(t);
        return mp1.equals(mp2);
    }

    static boolean question1MAMApp2 (String s, String t) {
        if (s.length() != t.length()) return false;
        HashMap<Character, Integer> mp1 = makeFreqMap(s);
        for (int i = 0; i < t.length(); i++) {
            Character ch = t.charAt(i);
            if (!mp1.containsKey(ch)) return false;
            int currFreq = mp1.get(ch);
            mp1.put(ch, currFreq-1);
        }

        for (Integer i : mp1.values()) {
            if (i != 0) return false;
        }

        return true;
    }

    static boolean question2 (String st1, String st2) {
        if (st1.length() != st2.length()) return false;
        HashMap<Character, Character> mp1 = new HashMap<>();
        for (int i = 0; i < st1.length(); i++) {
            Character ch1 = st1.charAt(i);
            Character ch2 = st2.charAt(i);
            if (!mp1.containsKey(ch1) && !mp1.containsValue(ch2)) {
                mp1.put(ch1, ch2);
            }
            else {
                if (mp1.get(ch1) == null) return false;
                if (!mp1.get(ch1).equals(ch2)) return false;
            }
        }
        return true;
    } // LeetCode Q no. 205. Isomorphic Strings

    static boolean question2MAM (String st1, String st2) { // T.C :- O(n^2)
        if (st1.length() != st2.length()) return false;
        HashMap<Character, Character> mp1 = new HashMap<>();
        HashSet<Character> set = new HashSet<>();
        for (int i = 0; i < st1.length(); i++) { // n operations
            Character ch1 = st1.charAt(i);
            Character ch2 = st2.charAt(i);
            if (mp1.containsKey(ch1)) {
                if (!mp1.get(ch1).equals(ch2)) return false;
            }
            else if (set.contains(ch2)) { // (mp1.containsValue(ch2)) :- n operations , we replaced it with (set.contains(ch 2)) :- 1 operation
                return false;
            }
            else {
                mp1.put(ch1, ch2);
                set.add(ch2);
            }
        }
        return true;
    }

    static void main(String[] args) {
        boolean ans = question1("keen", "knek");
        System.out.println(ans); // false

        boolean ans2 = question1MAM("keen", "knee");
        System.out.println(ans2); // true

        boolean ans3 = question1MAMApp2("keen", "keon");
        System.out.println(ans3); // false

        boolean ans4 = question2("b23", "f11");
        System.out.println(ans4); // false

        boolean ans5 = question2MAM("egg", "add");
        System.out.println(ans5); //  true
    }
}
