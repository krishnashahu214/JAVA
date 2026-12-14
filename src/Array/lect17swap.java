package Array;

public class lect17swap {
    static void swap(int a, int b){
        System.out.println("Original values before swap");
        System.out.println("a : " +a);
        System.out.println("b : " +b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("Original values after swap");
        System.out.println("a : " +a);
        System.out.println("b : " +b);
    }

    static void swapmethod2(int a, int b){
        System.out.println("Original values before swap");
        System.out.println("a : " +a);
        System.out.println("b : " +b);

        a = a + b; //ac = ao + bo 9+3=12
        b = a - b; //bc = ac - bo 12-3=9
        a = a - b; //ac = ac - bc 12-9=3

        System.out.println("Original values after swap");
        System.out.println("a : " +a);
        System.out.println("b : " +b);
    }


    static int[] reversearray(int arr[]){
        int ans[] = new int[arr.length];
        int j = 0;
        for (int i = arr.length-1; i>=0;i--){

            ans[j++] = arr[i]; // j++ post assginment increment function hai aur ++j pre increment
//            j++;
        }
        return ans;

//        int i = arr.length -1, j =0; // second approach
//        while (i>=0){
//            ans[j++] = arr[i--];
//        }
//        return ans;
    }

    static void reverse(int arr[], int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void inplace(int arr[]){
        int i = 0;
        int j = arr.length - 1;
        while(i<j){
            reverse(arr, i, j);
            i++;
            j--;
        }
        for (int K = 0; K<arr.length;K++){
            System.out.print(" "+arr[K]);
        }

    }


    static void rotate(int arr[], int z, int m){ // method 1 for rotation
        int k = z % m;
        int n = arr.length-1;
        for (int i = 0; i<k;i++){
            int temp = arr[arr.length - 1];
            for(int j = n; j>=1;j--) {
                arr[j] = arr[j-1];
            }
            arr[0] = temp;
        }
        for(int l = 0; l<arr.length;l++){
            System.out.print(" "+arr[l]);
        }
    }

    static int[] rotate2(int arr[], int z, int m){ //method 2 for rotation
        z = z % m;
        int ans[] = new int[m];
        int j = 0;

        for (int i=m-z; i<m;i++){
            ans[j++] = arr[i];
        }
        for (int i = 0;i<m-z;i++){
            ans[j++] = arr[i];
        }
        return ans;

    }

    static void inplace2(int arr[], int i, int j){

        while(i<j){
            reverse(arr, i, j);
            i++;
            j--;
        }
    }

    static void rotate3(int arr[], int z, int m){ // rotate method 3
        z = z % m;
        inplace2(arr, 0, m-z-1);
        inplace2(arr, m-z, m-1);
        inplace2(arr, 0, m-1);

        for (int i = 0; i<arr.length;i++){
            System.out.print(" "+arr[i]);
        }
    }




    static void main(String[] args) {
        int a = 9;
        int b = 3;
        int arr[] = {1, 2, 3, 4, 5};

//        swap(a,b); //method 1

//        swapmethod2(a,b); //method 2

//        int ans[] = new int[arr.length]; // reversing the array
//        ans = reversearray(arr);
//
//        for (int i = 0; i<arr.length;i++){
//            System.out.print(" "+ans[i]);
//        }

//        inplace(arr); // swapping number by their position without using another array.

//        rotate(arr, 8, arr.length); //ye method 1 rotate karne k liye

//        int mega[] = new int[arr.length]; // ye method 2 rotate karne k liye
//        mega = rotate2(arr, 77, arr.length);
//        for(int i = 0;i<arr.length;i++){
//            System.out.print(" "+mega[i]);
//        }

        rotate3(arr, 101, arr.length); // ye method 3 rotate karne k liye

    }
}
