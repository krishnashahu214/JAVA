package basiscofjava;
import java.util.Scanner;
public class forwhilequestions {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//        int num = 0;
//        int sum = 0;
//        while (n > 0) {
//            num = n % 10;
//            sum = sum + num;
//            n = n / 10;
//        }
//        System.out.println("Number of digits is "+sum);
        int ans = 0;
        for(int i = 1; i <= n;i++){
            if(i % 2 == 0){
                ans -= i;
            }
            else {
                ans += i;
            }
        }
        System.out.println(ans);
    }
}
