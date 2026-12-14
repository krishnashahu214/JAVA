package Array;

import java.util.Scanner;

public class arraybasics {
    void arraybasics(){
        Scanner sc = new Scanner(System.in);

        int arrayy []={1,2,3,4,5};

        //Type 1 of declaring
        int arr [][] = new int[2][2];
        arr [0][0] = 1;
        arr [0][1] = 2;
        arr [1][1] = 3;
        arr [1][0] = 4;

        //Type 2 of declaring
        int arra [][]  = {{1,2,3},{5,3,4}};

        //for loop
        for(int i = 0;i<2;i++){
            for (int j = 0;j<2;j++){
                System.out.println(arr[i][j]);
            }
        }
        System.out.println("Length of array is : "+arr.length);


        // For each loop
//        for (int num : arrayy){
//            System.out.println(num);
//        }




    }
    static void main(String[] args) {
        arraybasics obj1 = new arraybasics();
        obj1.arraybasics();

    }
}
