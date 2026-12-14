package PatternPrinting;

import java.util.Scanner;

public class trianglepattern {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows ");
        int n = sc.nextInt();


//        for (int i = 1; i<=n ; i++){
//            System.out.println();
//            for (int j = 1; j<=i ; j++) {
//                System.out.print("*");
//            }
//        }

//        int m = n;


//        for (int i = 1; i<=m ; i++){
//            System.out.println();
//            for (int j = 1; j<=n ; j++) {
//                System.out.print("*");
//            }
//            n -= 1;
//
//        }

        for (int i = 1; i<=n ; i++){
            System.out.println();
            for (int j = 1; j<=(n+1-i) ; j++) {
                System.out.print("*");
            }
        }
    }
}
