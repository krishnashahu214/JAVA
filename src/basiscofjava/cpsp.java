package basiscofjava;
import java.util.Scanner;
public class cpsp {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter cost price -> ");
        int i = sc.nextInt();
        System.out.println("Enter selling price -> ");
        int j = sc.nextInt();

        if (i>j){
            System.out.println("Seller occured a loss");
        } else if (i==j) {
            System.out.println("Seller neither occured profit nor loss");
        }
        else {
            System.out.println("Seller occured a profit");
        }
    }
}
