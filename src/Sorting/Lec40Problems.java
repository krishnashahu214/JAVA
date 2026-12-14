package Sorting;


import java.util.ArrayList;

public class Lec40Problems {

    static void Move0ToLast(int arr[]){
        int n = arr.length;

        for (int i = 0; i < n-1; i++){
            for (int j = i+1; j < n; j++){
                if (arr[i] == 0 && arr[j] != 0) {
                    Lec39InsertionSort.swap(arr, i, j);
                }
                if (arr[i] != 0) break;
            }
        }
    }

    static void Move0ToLastMAM(int arr[]){
        int n = arr.length;


        for (int i = 0; i < n-1; i++){
            boolean flag = false;
            for (int j = 0; j < n-i-1; j++){
                if (arr[j] == 0 && arr[j+1] != 0) {
                    Lec39InsertionSort.swap(arr, j, j+1);
                    flag = true;
                }

            }
            if (!flag) break; // flag == false
        }
    }

    static void LexographicalComparison(String arr[]){

        int n = arr.length;

        for (int i = 0; i < n-1; i++){
            int min_idx = i;
            for (int j = i+1; j < n; j++){
                if ((arr[j].compareTo(arr[min_idx]) < 0)){
                    min_idx = j;
                }
            }
            String temp = arr[i];
            arr[i] = arr[min_idx];
            arr[min_idx] = temp;
        }
    }

    static ArrayList<Integer> lexicalOrder(int n) {
        ArrayList<Integer> ans = new ArrayList<>(n);
        int org = n;
        int n_left = 0;
        if (n > 9) {
            n_left = n-9;
        }
        n = n - n_left;
        for (int i = 1; i <= n; i++){
            ans.add(i);
        }
        int first_no = 1;
        int last_no = 0;
        int index = 1;
        int allowed = 10;

        while (n_left != 0){
            if (allowed != 0){
                if ((first_no*10)+last_no <= org){
                    ans.add(index, (first_no*10)+last_no);
                }
                else break;
                index++;
                n_left--;
                last_no++;
                allowed--;
            }
            else {
                index ++;
                first_no++;
                last_no = 0;
                allowed = 10;
            }
        }
        return ans;
    }

    static void main(String[] args) {
        int arr[] = {0, 5, 0, 3, 4, 2};
//        Move0ToLast(arr);
//        Lec38SelectionSort.printArray(arr); // It moves 0 to last of the array written by me

//        Move0ToLastMAM(arr);
//        Lec38SelectionSort.printArray(arr); // It moves 0  to last of the array written by mam


        String Input[] = {"papaya", "lime", "lim", "watermelon", "apple", "mango", "kiwi"};

//        LexographicalComparison(Input); // It compares the Array of the String lexographically and rearranges it
//        for (String value: Input){
//            System.out.print(value + " ");
//        }


        ArrayList<Integer> ans = lexicalOrder(34); // LeetCode question
        System.out.println(ans);
    }
}
