package Strings;
import java.util.*;

public class SubStr {
    public static void main (String [] args){
//        String str = "abcd";
//        System.out.println(str.substring(2)); // cd

        String s = "physics";
        for (int i = 2; i < 4; i++){
            System.out.print(s.substring(i)); // ysicssics
        }
    }
}
