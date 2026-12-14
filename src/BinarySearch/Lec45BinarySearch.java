package BinarySearch;

public class Lec45BinarySearch {

    static int binarySearch(int arr[], int num){
        int n = arr.length;
        int st = 0, end = arr.length-1;
        int index = -1;
        while (st <= n-1){
            if (num < arr[st]){
                break;
            } else if (num > arr[end]) {
                break;
            }
            if (num == arr[st]){
                index = arr[st];
                break;
            } else if (num == arr[end]) {
                index = arr[end];
                break;
            }
            int mid = st+((end-st)/2);
            if (num >= arr[mid]){
                st = mid;
            }
            else {
                end = mid-1;
            }
        }
        return index;
    }

    static boolean binarySearchMAM(int arr[], int num){
        int n = arr.length;
        int st = 0, end = n-1; // 0 based indexing

        while (st <= end){
            int mid = st+((end-st)/2);
            if (arr[mid] == num){
                return true;
            } else if (num < arr[mid]) {
                end = mid-1;
            }
            else if (num > arr[mid]){
                st = mid+1;
            }
        }
        return false;
    }


    static int binarySearchRecursive(int arr[], int num, int st, int end, int index){
        if (st > end) return index;
        int mid = st+((end-st)/2);
        if (arr[mid] == num) return index = mid;
        else if (num < arr[mid]) {
            end = mid - 1;
        } else if (num > arr[mid]) {
            st = mid + 1;
        }
        index = binarySearchRecursive(arr, num, st, end, index);
        return index;
    }

    static boolean binarySearchRecursiveMAM(int arr[],  int st, int end, int target) {
        if (st > end) return false;
        int mid = st+((end-st)/2);
        if (target == arr[mid]){
            return true;
        } else if (target < arr[mid]){
            return binarySearchRecursiveMAM(arr, 0, mid-1, target);
        } else {
            return binarySearchRecursiveMAM(arr, mid+1, end, target);
        }
    }


    static int question1(int arr[], int num){ // Return the first index of a number in an array.
        int n = arr.length;
        int st = 0, end = n-1, mid = 0;
        int fo = -1; // First Occurrence

        while (st <= end){
            mid = st + ((end-st)/2);
            if (arr[mid] == num){
                fo = mid;
                end = mid - 1;
            }
            else if (arr[mid] < num){
                st = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return fo;
    } // Return the first index of a number in an array.

    static int question2(int arr[], int num){
        int n = arr.length;
        int st = 0, end = n-1, mid = 0;
        int lo = -1;

        while (st <= end){
            mid = st + ((end-st)/2);
            if (arr[mid] == num){
                lo = mid;
                st = mid + 1;
            }
            else if (arr[mid] < n){
                st = mid + 1;
            }
            else {
                end = mid-1;
            }
        }
        return lo;
    }

    static int question3(int num){
        int n = num;
        int sqrt = 0;
        n = n / 2;
        while (n >= 0){
            if (n*n >= num){
                sqrt = n;
            }
            n = n - 1;
        }
        return sqrt;
    }

    static int question3MAM(int num){
        int st = 0, end = num, mid, ans = -1;
        while (st <= end){
            mid = st + ((end - st)/2);
            int val = mid * mid; // we can use long here to avoid overflow
            if (val == num){
                return mid;
            }
            else if (val < num){
                st = mid + 1;
                ans = mid;
            }
            else {
                end = mid - 1;
            }
        }
        return ans;
    }


    static void main(String[] args) {
        int arr[] = {1,5,4,5,5,5,5,7};
//        int index = binarySearch(arr, 5); // This method is good but not the best
//        System.out.println(index);

//        System.out.println(binarySearchMAM(arr, 4)); // This method of binary search is taught by mam
//        int target = 0;
//        while (target != 10) {
//            System.out.printf("%d exists in arr: %b \n", target, binarySearchMAM(arr, target));
//            System.out.printf("%d exists in arr: %b \n", target, binarySearchRecursiveMAM(arr, 0, arr.length-1, target));
//            System.out.println();
//            target++;
//        }

//        int ans = binarySearchRecursive(arr, 4, 0, arr.length-1, -1); // This is the recursive implementation of binary search
//        System.out.println(ans);

//        System.out.println(binarySearchRecursiveMAM(arr, 0, arr.length-1, 4)); // This method is taught by mam which is better

//        int first_index = question1(arr, 15); // Return the first index of a number in an array.
//        System.out.println(first_index);

//        int last_index = question2(arr, 5); // Return the last index of a number in an array.
//        System.out.println(last_index);

//        int sqrt = question3(30); // Find the square root of a number
//        System.out.println(sqrt); // This approach uses linear search to find square root

        int sqrt = question3MAM(9); // Find the square root of a number
        System.out.println(sqrt); // This approach uses binary search to find square root


    }

}
