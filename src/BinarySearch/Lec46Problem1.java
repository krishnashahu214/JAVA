package BinarySearch;

public class Lec46Problem1 {

    static int problem1(int arr[]){
        int n = arr.length;
        int st = 0, end = n-1;
        int mid ;
        int min_index = 0;

        while (st <= end){
            mid = st + ((end-st)/2);
            if (arr[mid] < arr[min_index]){
                min_index = mid;
            }
            if (arr[mid] > arr[end]) {
                st = mid + 1;
            }
            else {
                end = mid-1;
            }
        }
        return min_index;
    }

    static int problem1MAM(int arr[]){
        int n = arr.length;
        int st = 0, end = n-1;
        int ans = -1;

        while (st <= end){
            int mid = st + ((end-st)/2);
            if (arr[mid] <= arr[end]){
                ans = mid;
                end = mid-1;
            }
            else {
                st = mid+1;
            }
        }
        return ans;
    }

    static int problem2(int arr[], int target){
        int n = arr.length;
        int st = 0, end = n-1;
        int mid;

        while (st <= end){
            mid = st + (end-st)/2;
            if (arr[mid] == target){
                return mid;
            }else if (arr[mid] < arr[end]){
                  if (target > arr[mid] && target <= arr[end]){
                      st = mid + 1;
                  }
                  else {
                      end = mid - 1;
                  }
            }else {
                if (target >= arr[st] && target < arr[mid]){
                    end = mid - 1;
                }
                else {
                    st = mid + 1;
                }
            }

        }
        return -1;
    }

    // Duplicate elements
    static int problem3(int arr[], int target){
        int n = arr.length;
        int st = 0, end = n-1;
        int mid;

        while (st <= end){
            mid = st + (end-st)/2;
            if (arr[mid] == target){
                return mid;
            }
            else if (arr[st] == arr[mid] && arr[mid] == arr[end]){
                st++;
                end--;
            }
            else if (arr[mid] <= arr[end]){
                if (target > arr[mid] && target <= arr[end]){
                    st = mid + 1;
                }
                else {
                    end = mid - 1;
                }
            }
            else {
                if (target >= arr[st] && target < arr[mid]){
                    end = mid - 1;
                }
                else {
                    st = mid + 1;
                }
            }

        }
        return -1;
    }

    static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8,9};
//        int min = problem1(arr); // Return the index of the minimum integer from the rotated array
//        System.out.println(min);

//        int min = problem1MAM(arr); // Same logic but with smaller code // i think code is wrong
//        System.out.println(min);

//        int index = problem2(arr, 3);
//        System.out.println(index);

//        int arr1[] = {1,1,1,1,1,1,2,2,2,3,3,3,1};
//        int ans = problem3(arr1, 10); // Find a number "x" in an array "arr1" which consists duplicate numbers.
//        System.out.println(ans);
    }
}
