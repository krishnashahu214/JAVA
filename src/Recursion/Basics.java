package Recursion;

public class Basics {

    static void increasing(int n){
//        if (n == 0){      // my ans
//            return;
//        }
//        increasing(n-1);
//        System.out.println(n);


        if (n == 1){           // mam's ans
            System.out.println(1);
            return;
        }
        increasing(n-1);
        System.out.println(n);
    }

    static void decreasing(int n){
//        if (n == 1){
//            System.out.println(1);
//            return;
//        }
//        System.out.println(n);
//        decreasing(n-1);

        if (n==0){
            return;
        }
        System.out.println(n);
        decreasing(n-1);
    }

    static void main(String[] args) {
//        increasing(5);

        decreasing(5);
    }
}
