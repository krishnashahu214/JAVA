package basiscofjava;

import java.util.Scanner;

public class reverseforloop {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int j = sc.nextInt();
        for(int i = j; i > 0; i--){
            System.out.println(i);
        }
    }
}
