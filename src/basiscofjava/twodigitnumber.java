package basiscofjava;
import java.util.Scanner;
public class twodigitnumber {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number ");
        int i = sc.nextInt();
        if(10<=i && i<=99){
            System.out.println("Number "+i+" is a two digit number");
        }
        else {
            System.out.println("Number "+i+" is not a two digit number");
        }

    }
}
