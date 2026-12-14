package ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class problems {

    static void reverselist(ArrayList<Integer> l1){
        int lft = 0;
        int rgt = l1.size() - 1;

        while (lft <= rgt) {
            Integer temp = Integer.valueOf(l1.get(lft));
            l1.set(lft, l1.get(rgt));
            l1.set(rgt, temp);
            lft ++;
            rgt --;
        }
    }

    static void DescSort(ArrayList<Integer> l1){
//        Collections.sort(l1);
        Collections.sort(l1, Collections.reverseOrder());
//        Collections.reverse(l1);

//        int lft = 0, rht = l1.size() - 1;
//
//        while(lft < rht){
//            if(l1.get(lft) < l1.get(rht)){
//                Integer temp = l1.get(lft);
//                l1.set(l1.get(lft), l1.get(rht));
//                l1.set(l1.get(rht), temp);
//            }
//            if(l1.get(lft) > l1.get(rht)){
//                lft ++;
//            }
//            if(l1.get(rht) < l1.get(lft)){
//                rht --;
//            }


//        }
    }

    static void main(String[] args) {
        ArrayList<Integer> l1 = new ArrayList<>();
        l1.add(0);
        l1.add(10);
        l1.add(3);
        l1.add(5);
        l1.add(22);
        l1.add(10);


//        System.out.println("Original List " + l1);  // Reversing the array list
//        reverselist(l1);
//        System.out.println("Reversed list " + l1);
//        Collections.reverse(l1);
//        System.out.println(l1);

//        DescSort(l1);  // sort in descending order
//        System.out.println(l1);

        ArrayList<String> s1 = new ArrayList<>();
        s1.add("Welcome ");
        s1.add("To ");
        s1.add("Physics ");
        s1.add("Wallah ");

        Collections.sort(s1);
        System.out.println(s1);
        Collections.sort(s1, Collections.reverseOrder());
        System.out.println(s1);
    }
}
