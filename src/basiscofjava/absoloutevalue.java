package basiscofjava;

import java.util.Scanner;

public class absoloutevalue {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number ");
        int i = sc.nextInt();
        int j;
        if(i<0){
            j = i * -1;
        } else {
            j= i;

        }
        System.out.println("The absolute vslue of "+i+" is "+j);
    }
}
