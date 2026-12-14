package basiscofjava;
import java.util.Scanner;
public class greatestof {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st number ");
        int i = sc.nextInt();
        System.out.println("Enter 2nd number ");
        int j = sc.nextInt();
        System.out.println("Enter 3rd number ");
        int k = sc.nextInt();

        if (i>j && i>k){
            System.out.println("The greatest number is "+i);
        } else if (j>i && j>k){
            System.out.println("The greatest number is "+j);
        }else if (k>j && k>i) {
            System.out.println("The greatest number is " + k);
        }else if (i == j && i == k){
            System.out.println("All numbers are equal");
        } else if (i==j) {
            System.out.println("First number "+i+" and Second number "+j+" are equal");

        } else if (i==k) {
            System.out.println("First number "+i+" and Third number "+k+" are equal");

        } else if (k==j) {
            System.out.println("Third number "+k+" and Second number "+j+" are equal");

        }
    }
}
