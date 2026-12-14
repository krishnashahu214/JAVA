package Strings;

public class StrBuilder {
    static void reversefunc(StringBuilder str){
        int lft = 0, rht = str.length()-1;

        while (lft < rht){
            char temp = str.charAt(lft);
            str.setCharAt(lft, str.charAt(rht));
            str.setCharAt(rht, temp);

            lft ++;
            rht --;
        }

    }
    public static void main(String [] args){
        StringBuilder str = new StringBuilder("hello"); // initialy we get a capacity of 16 we can give manually like 100
//        str += "world"; // this will raise error in StringBuilder
        str.append("world");
        System.out.println(str);

        str.setCharAt(0, 'm');
        System.out.println(str);

        str.append(true);
        System.out.println(str);

        str.append(10);
        System.out.println(str);

        str.insert(2, 'y');
        System.out.println(str);

        str.deleteCharAt(2);
        System.out.println(str);

        str.reverse();
        System.out.println(str);

        reversefunc(str);
        System.out.println(str);

        str.delete(2,4);
        System.out.println(str);

        System.out.println(str.substring(5));
    }
}
