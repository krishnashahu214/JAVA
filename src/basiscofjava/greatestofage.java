package basiscofjava;

import java.util.Scanner;

public class greatestofage {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st age ");
        int i = sc.nextInt();
        System.out.println("Enter 2nd age ");
        int j = sc.nextInt();
        System.out.println("Enter 3rd age ");
        int k = sc.nextInt();

        if (i>j){
            if (i>k){
                System.out.println(i+" is the greatest age");
            }
            else {
                System.out.println(k+" is the greatest age");
            }
        }
        else {
            if (j>k){
                System.out.println(j+" is the greatest age");
            }
            else {
                System.out.println(k+" is the greatest age");
            }
        }


    }
}
