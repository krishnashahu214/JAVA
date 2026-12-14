package HashMap;
import java.util.*;

public class Lecture61PracticeQuestions3to4 {

    static int [] question3MAM (int arr[], int target) {
        int n = arr.length;
        int ans[] = {-1};
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                if (arr[j] == target - arr[i]) {
                    ans = new int[]{j, i};
                    return ans;
                }
            }
        }
        return ans;
    } // LeetCode question no. 1. Two Sum // T.C :- O(n^2), 38 ms, S.C :-

    static int [] question3 (int arr[], int target) {
        int n = arr.length;
        int ans[] = {-1};
        HashMap <Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            mp.put(arr[i], i);
        }
        for (int i = 0; i < n; i++) {
            int find = target - arr[i];
            Integer foundIndex = mp.get(find);
            if (foundIndex != null && foundIndex != i) {
                ans = new int[] {i, foundIndex};
            }
        }
        return ans;
    } // T.C :- O(2n), 6ms, S.C :- 46.4mb

    static int [] question3MAMApp2 (int arr[], int target) {
        int n = arr.length;
        int ans[] = {-1};
        HashMap <Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int partner = target - arr[i];
            if (mp.containsKey(partner)) {
                ans = new int[] {i, mp.get(partner)};
                return ans;
            }
            else {
                mp.put(arr[i], i);
            }
        }
        return ans;
    } // best approach T.C :- O(n), 3ms, S.C :- 47.1mb

    static int question4 (int arr[]) {
        HashMap <Integer, Integer> mp = new HashMap<>();
        int n = arr.length;
        int maxLength = 0;
        int prefixSum = 0;
        mp.put(0, -1);
        for (int i = 0; i < n; i++) {
            prefixSum += arr[i];
            if (!mp.containsKey(prefixSum)) {
                mp.put(prefixSum, i);
            }
            else {
                int length = i - mp.get(prefixSum);
                if (length > maxLength) maxLength = length;
            }
        }
        return maxLength;
    } // GFG question Largest subarray with 0 sum

    static void main(String[] args) {
        int arr[] = {2,7,11,15};
        int ans[] = question3(arr, 9);
        System.out.println(ans[0] + ", " + ans[1]); // 1, 0

        int ans2[] = question3MAM(arr, 9);
        System.out.println(ans2[0] + ", " + ans2[1]); // 1, 0

        int ans3[] = question3MAMApp2(arr, 9);
        System.out.println(ans3[0] + ", " + ans3[1]); // 1, 0

        int arr2[] = {15, -2, 2, -8, 1, 7, 10, -25};
        int ans4 = question4(arr2);
        System.out.println(ans4); // 8
    }
}
