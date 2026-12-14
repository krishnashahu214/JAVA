package OOPS;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListQuestion {

    public static class Arraylist{
        int arr[] = new int[5];
        int i = 0;
        int size = 0;

        public int get(int index){
            return arr[index];
        }

        public void set(int index, int value){
            arr[index] = value;
        }


//        public void add(int value){
//            if ( i >= arr.length){
//                int brr[] = new int [size];
//                for (int k = 0; k < size; k++){
//                    brr[k] = arr[k];
//                }
//                arr = new int [brr.length*2];
//                for (int k = 0; k < size; k++){
//                    arr[k] = brr[k];
//                }
//            }
//            arr[i++] = value;
//            size++;
//        }

        public void addSir(int value){ // Taught by sir
            if (i == arr.length){
                int brr[] = Arrays.copyOf(arr, arr.length*2);
                arr = brr;
            }
            arr[i++] = value;
            size++;
        }
    }

    static void main(String[] args) {
        Arraylist arr = new Arraylist();
        ArrayList<Integer> test = new ArrayList<>();
        arr.addSir(1);
        arr.addSir(1);
        arr.addSir(1);
        arr.addSir(1);
        arr.addSir(1);
        arr.addSir(1);
        arr.addSir(1);
        arr.addSir(1);
        arr.addSir(1);



        System.out.println(arr.size);

    }
}
