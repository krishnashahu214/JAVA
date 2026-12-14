package Strings;

import java.util.*;
import java.util.ArrayList;

public class StringsBasics {
    static void main(String[] args) {
//        char arr [] = new char[10];
//        arr[0] = 'y';
//        arr[1] = 'y';
//        arr[2] = 'y';
//        arr[3] = 'y';
//        arr[4] = 'y';
//        arr[5] = 'y';
//        arr[6] = 'y';
//        arr[7] = 'y';
//        arr[8] = 'y';
//        arr[9] = 'y';
//        for (int i = 0; i < 10; i++){
//            System.out.print(" " + arr[i]); // y y y y y y y y y y
//        }
//
//
//        ArrayList<Character> a1 = new ArrayList<>();
//        a1.add('h');
//        a1.add('h');
//        a1.add('h');
//        a1.add('h');
//        a1.add('h');
//        a1.add('h');
//        a1.add('h');
//        a1.add('h');
//        a1.add('h');
//        a1.add('h');
//        System.out.println(a1); // [h, h, h, h, h, h, h, h, h, h]


//        char str1 = 'A';
//        System.out.println(str1);


        Scanner sc = new Scanner(System.in);
//        String str = "College Wallah";
//        System.out.println(str);

//        String s = sc.next();
//        System.out.println(s);  // Input :- Krishna Shahu // Output :- Krishna

//        String s1 = sc.nextLine();
//        System.out.println(s1);  // Input :- Krishna is a student of machine learning          // Output :- Krishna is a student of machine learning

        String str = "Physics Wallah";
//
//        System.out.println(str.length()); // 14
//
//        char ch = str.charAt(5);
//        System.out.println(ch); // c
//
//        System.out.println(str.indexOf('l')); // 10
//        System.out.println(str.lastIndexOf('l')); // 11

        String gtr = "Ahysics Wallah";
//        System.out.println(str.compareTo(gtr)); // 15
//
//        System.out.println(str.contains("Wall")); // true
//
//        System.out.println(str.endsWith("ah")); // true
//
//        System.out.println(str.startsWith("Ph")); // true
//
//        System.out.println(str.toLowerCase()); // physics wallah
//
//        System.out.println(str.toUpperCase()); // PHYSICS WALLAH
//
        String str3 = str.concat(gtr);
        System.out.println(str3); // Physics WallahAhysics Wallah

//        String r = "80";
//        System.out.println(str3.concat(r)); // Physics WallahAhysics Wallah80

        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");

        System.out.println(s1==s2);  // true
        System.out.println(s1==s3);  // false
        System.out.println(s1.equals(s3));  // true


    }
}
