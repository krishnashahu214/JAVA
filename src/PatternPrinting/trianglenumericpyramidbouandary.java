package PatternPrinting;

import java.util.Scanner;

public class trianglenumericpyramidbouandary {
    static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter number of rows ");
//        int n = sc.nextInt();

//        for (int i = 1; i <= n; i++) {
//            for (int j = (n - i); j >= 1; j--) {
//                System.out.print(" ");
//            }
//            for (int l = i;l <=i; l++) {
//                System.out.print(i);
//            }
//            for (int k = i-1; k<=i; k++){
//                System.out.print('&');
//            }
//
//            System.out.println();
//        }


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows");
        int n = sc.nextInt();
        for (int i = 1;i<=n;i++){
            for (int j = 1;j<=n-i;j++){
                System.out.print(" ");
            }
            for (int k = 1;k<=2*i-1;k++){
                if(k==1||k==2*i-1||i==n){
                    System.out.print(i);
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }


    }
}