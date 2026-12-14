package BinarySearch;

public class Lec47Problem2 {

    static boolean problem1(int arr[][], int target){
        int n = arr.length;
        int m = arr[0].length;

        int stx = 0, sty = 0;
        int endx = m-1, endy = n-1;
        int midx, midy;

        while (sty <= endy && stx <= endx){
            midy = sty + (endy-sty)/2;
            midx = stx + (endx-stx)/2;

            if (target == arr[midy][midx]){
                return true;
            }
            else if (target < arr[midy][stx]) {
                endy = midy - 1;
            }
            else if (target > arr[midy][endx]) {
                sty = midy + 1;
            }
            else {
                if (target < arr[midy][midx]){
                    endx = midx - 1;
                }
                else {
                    stx = midx + 1;
                }
            }
        }
        return false;
    }

    static boolean problem1MAM(int arr[][], int target){
        int n = arr.length;
        int m = arr[0].length;

        int st = 0;
        int end = n*m - 1;
        int mid;

        while (st <= end){
            mid = st + (end-st)/2;
            int r = mid/m;
            int c = mid%m;
            if (arr[r][c] == target) return true;
            else if (target < arr[r][c]) {
                end = mid - 1;
            }
            else {
                st = mid + 1;
            }
        }
        return false;
    }

    static int problem2(int arr[]){
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        int st = 0, end = n - 1;

        while (st <= end){
            int mid = st + (end-st)/2;
            if (arr[mid] > max){
                max = arr[mid];
            }
            else if (arr[mid+1] > arr[mid]){
                st = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return max;

    }

    static int problem2MAM(int arr[]){
        int n = arr.length;
        int max = -1;
        int st = 0, end = n - 1;

        while (st <= end){
            int mid = st + (end-st)/2;

            if (arr[mid+1] > arr[mid]){
                max = mid + 1;
                st = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return max;

    }

    static int problem3MAM(int arr[]){
        int n = arr.length;
        int st = 0, end = n - 1;
        int ans = -1;

        while (st <= end){
            int mid = st + (end-st)/2;
            if ((mid == 0 || arr[mid] > arr[mid-1]) && (mid == n-1 || arr[mid] > arr[mid+1])){
                return mid;
            }
            else if (arr[mid] < arr[mid + 1]){
                st = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return ans;
    }

    static void main(String[] args) {
        int arr[][] = {
                {2,4,5,7},
                {10,11,16,20},
                {23,30,34,60}
        };
//        System.out.println(problem1(arr, 34)); // Thia method is good but does not give the minimum time complexity, mam gave better approach

//        System.out.println(problem1MAM(arr, 34)); // This uses the minimum time complexity

        int arr1[] = {0 , 5, 4, 3, 2};
//        int ans = problem2(arr1); // It returns the peak element // Q. Return the peak element index of the array leetCode 852.
//        System.out.println(ans);

//        int ans = problem2MAM(arr1); // It returns the peak element index
//        System.out.println(ans);

        int arr2[] = {0,1,2,3,2,1,3,4,5,6,7,5,4};
        int ans = problem3MAM(arr2); // Find the peak element in arrays such as mentioned above leetCode 162.
        System.out.println(ans);
    }
}
