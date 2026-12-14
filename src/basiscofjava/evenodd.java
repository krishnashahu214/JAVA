package basiscofjava;
import java.util.Scanner;
public class evenodd {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number ");
        int i = sc.nextInt();
        if(i%5==0){
            System.out.println("Number is divisible by 5"+i);
        }
        else {
            System.out.println("Number is not divisible by 5 "+i);
        }
    }
}
