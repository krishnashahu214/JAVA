package Array;

import java.util.Scanner;

public class frequencyarray {
    static int freqarray(int arr[], int z){
        int freq[] = new int[10005];

        for(int i=0; i<arr.length;i++){
            freq[arr[i]]++;
        }
        return freq[z];
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements in the array ");
        int x = sc.nextInt();

        System.out.println("Enter the "+x+" elements");
        int arr[] = new int[x];
        for (int i =0; i<x; i++){
            arr[i] = sc.nextInt();
        }

//        int frq[] = freqarray(arr); // alag se freq array banakar usme values store karwa sakte hai fir usme se value nikalkar yes or no prediction le sakte hai
        System.out.println("Enter the number of queries");
        int y = sc.nextInt();
        System.out.println("Enter the query");
        while (y>0){

            int m = sc.nextInt();
            if (freqarray(arr, m) > 0 ){
                System.out.println("YES");
            }
            else {
                System.out.println("NO");
            }
            y--;
        }
    }

}
