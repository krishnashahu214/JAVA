package HashMap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Lecture61PracticeQuestions5to6 {

    static boolean question5 (int arr[], int target) {
        HashMap<Integer, Integer> mp = new HashMap <>();
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                int sum = arr[i] + arr[j];
                int left = target - sum;
                if (mp.containsKey(left)) {
                    return true;
                }
                else {
                    mp.put(arr[j], j);
                }
            }
            mp.clear();
        }
        return false;
    } // GFG question Largest subarray with 0 sum

    static List<List<Integer>> question6(int[] nums) {
        HashMap <Integer, Integer> mp = new HashMap<>();
        int n = nums.length;
        List <List<Integer>> ans = new ArrayList <>();
        int k = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                int sum = nums[i] + nums[j];
                int left = 0 - sum;
                if (mp.containsKey(left)) {
                    ans.add(new ArrayList <>());
                    ans.get(k).add(nums[i]);
                    ans.get(k).add(nums[j]);
                    ans.get(k++).add(nums[mp.get(left)]);
                }
                else {
                    mp.put(nums[j], j);
                }
            }
            mp.clear();
        }
        for (int i = 0; i < ans.size(); i++) {
            ans.get(i).sort(null);
        }
        int size = ans.size();
        for (int i = 0; i < size-1; i++) {
            for (int j = i+1; j < ans.size(); j++) {
                if (ans.get(i).equals(ans.get(j))) {
                    ans.remove(j);
                    j--;
                }
            }
        }
        return ans;
    } // LeetCode question no. 15. 3Sum // Nice try but has time limit exceeded error.

    static List<List<Integer>> question6App2(int[] nums) {
        Arrays.sort(nums);
        List <List<Integer>> ans = new ArrayList <>();
        int n = nums.length;
        int k = 0;
        for (int i = 0; i < n-2; i++) {
            int l = i+1, r = n-1;
            while (l < r) {
                int target = nums[i] * -1;
                int sum = nums[l] + nums[r];
                if (sum == target) {
                    ans.add(new ArrayList <>());
                    ans.get(k).add(nums[i]);
                    ans.get(k).add(nums[l]);
                    ans.get(k++).add(nums[r]);
                    l++;
                    r--;
                }
                else if (sum < target) {
                    l++;
                }
                else {
                    r--;
                }
            }
        }
        // Using distinct() which relies on equals() and hashCode() of the elements
        ans = ans.stream().distinct().collect(Collectors.toList());
        return ans;
    } // // LeetCode question no. 15. 3Sum // Answer worked but took help of gemini for removing similar list but then also not the best approach

    static int question7 (int arr[], int target) {
        HashMap <Integer, Integer> mp = new HashMap<>();
        int n = arr.length;
        int prefixSum = 0;
        int count = 0;
        int s = 0;
        mp.put((0), -1);
        for (int i = 0; i < n; i++) {
            prefixSum += arr[i];
            int needed = prefixSum - target;
            if (arr[i] == target) count++;
            if (mp.containsKey(needed)) {
                count++;
                s = mp.get(needed);
                mp.put(prefixSum,i);
            }
            else {
                if (!mp.containsKey(prefixSum)) {
                    mp.put(prefixSum, i);
                }
            }
        }
        if (s == -1) count = n;
        return count;
    } // Find the count of the subarrays whose sum = target

    static int question7App2 (int arr[], int target) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        int prefixSum = 0;
        int count = 0;

        // Base case: prefix sum 0 has occurred once
        mp.put(0, 1);

        for (int num : arr) {
            prefixSum += num;

            // Check if (prefixSum - target) has occurred before
            int needed = prefixSum - target;
            if (mp.containsKey(needed)) {
                count += mp.get(needed);
            }

            // Update frequency of current prefixSum
            mp.put(prefixSum, mp.getOrDefault(prefixSum, 0) + 1); // mp.getOrDefault(prefixSum, 0) → looks up the current count of this prefix sum in the map. If it doesn’t exist yet, return 0.
        }

        return count;
    } // Approach 1 can give error in some cases

    static void main(String[] args) {
//        int arr [] = {1, 4, 45, 6, 10, 8};
//        boolean ans = question5(arr, 13);
//        System.out.println(ans); // true

//        int nums[] = {-1,0,1,2,-1,-4};
//        System.out.println(question6App2(nums)); // [[-1, -1, 2], [-1, 0, 1]]
//        System.out.println(question6(nums)); // [[-1, 0, 1], [-1, -1, 2]]

        int arr2 [] = {2, 3}; // 1,0,7,3,4,21,14
        System.out.println(question7(arr2, 2)); // 3

        System.out.println(question7App2(arr2, 2)); // 3
    }
}
