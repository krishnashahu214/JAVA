package Array;


import java.util.Arrays;
import java.util.Scanner;

class occurences{
    static int count(int arr[], int x){
        int count = 0;
        for (int i = 0; i<arr.length;i++){
            if(arr[i]==x){
                count++;
            }
        }
        return count;
    }
}

class lastoccurence{
    static int lastcount(int arr[], int x){
        int lastoccurence = -1;
        for (int i = 0; i<arr.length;i++){
            if(arr[i]==x){
                lastoccurence = i;
            }
        }
        return lastoccurence;
    }
}

class strictlygreater{
    static int greater(int arr[], int x){
        int count = 0;
        for (int i = 0; i<arr.length;i++){
            if(arr[i]>x){
                count++;
            }
        }
        return count;
    }
}

class sortedarray1{
    static boolean increase(int arr[]){
        int j = 0;
        for (int i = 1; i<arr.length;i++){
            if(arr[i]<=arr[j]){
                return false;
            }
            else{
                j++;
            }
        }
        return true;
    }
}


class largestandsmallest{
    static int[] bigandsmall(int arr[]){
//        int big = 0;
//        int small = arr[0];
//        int ans[] = new int[2];
//        ans[0] = big;
//        ans[1] = small;
//
//        for (int i =0; i<arr.length;i++){
//            if(arr[i]<= small){
//                small = arr[i];
//            }
//            if (arr[i]>=big){
//                big = arr[i];
//            }
//        }
//        for (int i = 0; i<2; i++){
//            System.out.println(ans[i]);
//        }
//        return ans;
        Arrays.sort(arr);
        return arr;
    }
}
public class array2problem {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to check ");
        int x = sc.nextInt();
        System.out.println("Enter the length of array");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements");
        for (int i = 0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("The answer is ");
//        System.out.println(occurences.count(arr, x)); // ye total occurences

//        System.out.println(lastoccurence.lastcount(arr,x)); // ye last occcurence

//        System.out.println(strictlygreater.greater(arr, x)); // ye strictly greater

//        System.out.println(sortedarray1.increase(arr)); // ye sorted array

        int ans[] = largestandsmallest.bigandsmall(arr); // ye smallest aur largest hai
        System.out.print("The "+x+"th smallest element is ");
        System.out.println(ans[x-1]);
        System.out.print("The largest element is ");
        System.out.println(ans[arr.length-1]);

    }
}
