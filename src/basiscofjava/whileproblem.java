package basiscofjava;
import java.util.Scanner;
public class whileproblem {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        int sum = 0;
        int num = 1;

        while (num <= i){
            //System.out.println(num);
            sum = sum + num ;
            num ++ ;

        }
        System.out.println(sum);
    }
}
