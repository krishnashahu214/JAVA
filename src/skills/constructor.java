package skills;

import java.util.Scanner;

class consu1{

    int a;
    int b;
    consu1(int x, int y){ //ye constructor hai, sirf initialize karne ke liye use hota hai.
         a = x;
         b = y;
    }
    int add(){ // ye method hai isse ans return hota hai
        return a+b;
    }
    int sub(){ // ye bhi method hai isse ans return hota hai
        return a-b;
    }
        }
public class constructor {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input x value");
        int x = sc.nextInt();
        System.out.println("Input y value");
        int y = sc.nextInt();

        consu1 obj1 = new consu1(x,y);

        System.out.println(obj1.add());
        System.out.println(obj1.sub());

    }
}
