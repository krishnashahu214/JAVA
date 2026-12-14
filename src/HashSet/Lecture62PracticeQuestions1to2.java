package HashSet;

import java.util.HashSet;

public class Lecture62PracticeQuestions1to2 {

    static int question1(int [] nums) {
        /*Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence.
        You must write an algorithm that runs in O(n) time.*/

        HashSet<Integer> hs = new HashSet <>();
        int maxStreak = 0;
        for (int num : nums) hs.add(num);
        for (int num : hs) {
            if (!hs.contains(num-1)){ // hs is starting point of a sequence
                int currNum = num;
                int currStreak = 1; // length of current consecutive sequence
                while (hs.contains(currNum+1)) {
                    currStreak++;
                    currNum++;
                }
                maxStreak = Math.max(maxStreak, currStreak);
            }
        }
        return maxStreak;
    } // LeetCode Question no. 128. Longest Consecutive Sequence

    static int question2(int [] arr) {
        /*
        Andryusha is an orderly boy and likes to keep things in their place.
        Today he faced a problem to put his socks in the wardrobe.
        He has n distinct pairs of socks which are initially in a bag.
        The pairs are numbered from 1 to n.
        Andryusha wants to put paired socks together and put them in the wardrobe.
        He takes the socks one by one from the bag, and for each sock he looks whether the pair of this sock has been already took out of the bag, or not.
        If not (that means the pair of this sock is still in the bag), he puts the current socks on the table in front of him.
        Otherwise, he puts both socks from the pair to the wardrobe.
        Andryusha remembers the order in which he took the socks from the bag.
        Can you tell him what is the maximum number of socks that were on the table at the same time?
        */


        HashSet <Integer> st = new HashSet<>();
        int mxSize = 0;
        int size = 0;
        for (int num : arr) {
            if (!st.contains(num)) {
                st.add(num);
                size++;
                if (size > mxSize) mxSize = size;
            }
            else {
                st.remove(num);
                size--;
            }
        }
        return mxSize;
    }

    static void main(String[] args) {
//        int nums [] = {100,4,200,1,3,2};
//        System.out.println(question1(nums)); // 4

        int arr [] = {2,1,1,3,2,3};
        System.out.println(question2(arr)); // 2

    }
}
