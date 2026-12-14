package BackTracking;

import java.util.ArrayList;
import java.util.List;

public class permutations {

    static void permutationOfAString (String st, String t, List<String> ans) {

        if (st.equals("")) { // st.IsEmpty // We only cannot write this -> (st == ""), because it compares the addresses while .equals method compares the values
            ans.add(t);
            return;
        }

        for (int i = 0; i < st.length(); i++) {
            char ch = st.charAt(i);
            String left = st.substring(0,i);
            String right = st.substring(i+1);
            String rem = left + right;
            permutationOfAString(rem, t+ch, ans);
        }
    }


    static void permutationOfAnIntArray (ArrayList<Integer> arr, ArrayList<Integer> t) {

        if (arr.isEmpty()) {
            System.out.println(t);
            return;
        }

        for (int i = 0; i < arr.size(); i++) {
            int temp = arr.remove(i);
//            System.out.println("Added to t "+temp);
            t.add(temp);
//            System.out.println("Array arr : " +arr);
//            System.out.println("Array t : " +t);
            permutationOfAnIntArray(arr, t);
            int rm = t.removeLast();
//            System.out.println("removed from t "+rm);
//            System.out.println("Array arr : " +arr);
//            System.out.println("Array t : " +t);
            arr.addFirst(rm);
        }
    } // Wrong


    static void helper(int[] nums, List<Integer> ds, boolean isValid [], List<List<Integer>> ans){
        if (ds.size()==nums.length) {
            List<Integer> list = new ArrayList<>();
            for (var i : ds) {
                list.add(i);
            }
            ans.add(list);
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (isValid[i] == false) {
                ds.add(nums[i]);
                isValid[i] = true;
                helper(nums, ds, isValid, ans);
                isValid[i] = false;
                ds.removeLast();
            }
        }

    }

    static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>(); // mandatory
        List<Integer> ds = new ArrayList<>(); // S.C. :- O(n)
        boolean isValid [] = new boolean[nums.length]; // S.C. :- O(n)
        helper(nums, ds, isValid, ans);
        return ans;
    } // LeetCode question no. 46. Permutations


    // Best result giving approach
    static void helper(int[] nums, int index, List<List<Integer>> ans){
        if (index >= nums.length-1){
            List<Integer> list = new ArrayList<>();
            for (var i : nums) {
                list.add(i);
            }
            ans.add(list);
            return;
        }

        for (int i = index; i < nums.length; i++) {
            swap(i, index, nums);
            helper(nums, index+1, ans);
            swap(i, index, nums);
        }
    }

    static void swap (int i, int j, int nums[]) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    static List<List<Integer>> permuteApp2(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>(); // mandatory
        helper(nums, 0, ans);
        return ans;
    }

    static void main(String[] args) {
        String st = "abc";
        List<String> ans = new ArrayList<>();
        permutationOfAString(st, "", ans);
        System.out.println(ans); // [abc, acb, bac, bca, cab, cba]


        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        ArrayList<Integer> t = new ArrayList<>();
        permutationOfAnIntArray(arr, t);

        int nums [] = {1,2,3};
        List<List<Integer>> ans3 = permute(nums);
        System.out.println(ans3); // [[1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], [3, 2, 1]]

        List<List<Integer>> ans4 = permuteApp2(nums);
        System.out.println(ans4); // [[1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 2, 1], [3, 1, 2]]

    }
}
