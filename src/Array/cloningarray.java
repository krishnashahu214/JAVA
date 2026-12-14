package Array;

import java.util.Arrays;

public class cloningarray {
    static void printArray(int arr []){
        for (int i = 0;i < arr.length; i++){
            System.out.print(arr[i]);
        }
    }
    static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        System.out.println("Original array ");
        printArray(arr);
        System.out.println();




//        int arr3[] = arr.clone(); //1st method is to clone
//        arr3[1] = 0;
//        arr3[2] = 0;
//        System.out.println();
//        System.out.println("Changed array 3");
//        printArray(arr3);
//        System.out.println();
//        System.out.println("Original array");
//        printArray(arr);
//        System.out.println();
//


//        int arr3[] = Arrays.copyOf(arr,3); //2nd method is to clone
        int arr3[] = Arrays.copyOfRange(arr,1, 4);
//        arr3[1] = 0;
//        arr3[2] = 0;
        System.out.println();
        System.out.println("Changed array 3");
        printArray(arr3);
        System.out.println();
        System.out.println("Original array");
        printArray(arr);
        System.out.println();




        int arr2[] = arr;
        arr2[1] = 0;
        arr2[2] = 0;
        System.out.println("Changed array 2");
        printArray(arr2);
        System.out.println();
        System.out.println("Original array");
        printArray(arr); // original array also incurred changes but we made chnages only in arr2. beacause it refernce the address not the values to do so we have to clone the array




    }
}
