package basiscofjava;
import java.util.Scanner;
public class continuekeyword {
    static void main(String[] args) {

        //forloop and labels
        myloop : for (int i = 1;i<=50; i++){
            if (i % 3 ==0 ){
                continue myloop;
            }
            System.out.println(i);
        }

        //whileloop

//        int i = 1;
//        while (i <= 50){
//            if (i % 3 == 0){
//                i++;
//                continue;
//            }
//            System.out.println(i);
//            i++;
//        }
    }
}
