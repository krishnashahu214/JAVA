package numbers;

import java.util.Scanner;

public class binarytodecimal {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int n = sc.nextInt();

        int ans = 0;
        int pw = 1;

        while(n>0){
            int unit_digit = n % 10 ;
            ans = ans + (unit_digit* pw);
            n = n/10;
            pw = pw * 2;
        }
        System.out.println(ans);
    }
}
