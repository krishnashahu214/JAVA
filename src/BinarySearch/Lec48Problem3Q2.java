package BinarySearch;

public class Lec48Problem3Q2 {

    static boolean checkDistance(int arr[], int minDist, int noOfRider){
        int n = arr.length;
        int initial = arr[0];
        int riderCount = 1;
        for (int i = 1; i < n; i++){
            if ((arr[i] - initial) >= minDist){
                riderCount++;
                initial = arr[i];
            }
        }
//        System.out.println(minDist);
//        System.out.println(riderCount >= noOfRider);
        return riderCount >= noOfRider;
//        if (riderCount >= noOfRider) return true;
//        return false;
    }

    static int problem2(int arr[], int n, int noOfRider){
        if (noOfRider > n) return -1;
        int st = 1, mid, end = (int)1e9;
        int ans = 0;

        while (st <= end){
            mid = st + (end-st)/2;
            if (checkDistance(arr,mid, noOfRider)) { // can k kids be placed such that no 2 kids have distance lesser than mid
                ans = mid;
                st = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return ans;
    }

    static void main(String[] args) {
        int arr[] = {1, 2, 4, 8, 9};
        int ans = problem2(arr, arr.length, 4);
        /*
        * A new racing track for kids is being built in New York with 'n' starting spots. The spots are located along a straight line at positions x1, x2... xn(xi <=10^9). For each 'i', xi+1 > xi.
          At a time only 'm' children are allowed to enter the race. Since the race track is for kids, they may run into each other while running. To prevent this, we want to choose the starting spots such that the minimum distance between any two of them is as large as possible. What is the largest minimum distance?
          The first line of input will contain the value of n, the number of starting spots.
          The second line of input will contain the n numbers denoting the location of each spot. The third line will contain the value of m, number of children.
          0001 1000
          Input 5
          12489
          3
          Output 3
        *
        *
        *
        *
        * Time Complexity = O(nlogN)
        * Space Complexity = O(1)
        * */
        System.out.println(ans);
    }
}
