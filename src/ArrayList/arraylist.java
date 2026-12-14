package ArrayList;
import java.util.ArrayList;
public class arraylist {
    static void main(String[] args) {
        //array list is same as array but here we do not define the size of the array.

        // wrapper classes
//        Integer i = new Integer(4); This method will be deprecating that's why the new method id mentioned below
//        Integer i = Integer.valueOf(4);
//        System.out.println(i);
//        Float f = Float.valueOf(4.5f);
//        System.out.println(f);

        ArrayList<Integer> l1 = new ArrayList<>();
//        ArrayList<Boolean> l2 = new ArrayList<>();
//        ArrayList<Float> l3 = new ArrayList<>();

        // add new element
        l1.add(5); // 5
        l1.add(6); // 6
        l1.add(7); // 7
        l1.add(8); // 8

//        // get an element at index i
//        System.out.println(l1.get(1)); // 6

//        // get all elements of the arraylist
//        for (int i = 0; i < l1.size(); i++){ // .size() method is used to get the length of the arraylist
//            System.out.println(l1.get(i)); // 5 6 7 8
//        }

        // you can directly print the array list without using for loop
        System.out.println(l1); // [5, 6, 7, 8]

        // adding element at i index
        l1.add(1, 100);
        System.out.println(l1); // [5, 100, 6, 7, 8]

        // modifying element at index i
        l1.set(1, 10);
        System.out.println(l1); // [5, 10, 6, 7, 8]

        // removing an element at index i
        l1.remove( 1);
        System.out.println(l1); // [5, 6, 7, 8]


        // removing an element e
//        System.out.println(l1.remove(Integer.valueOf(7)));
        l1.remove(Integer.valueOf(7));
        System.out.println(l1); // [5, 6, 8]


        // checking if an element exist
        boolean ans = l1.contains(Integer.valueOf(60));
        System.out.println(ans); // false


        // if you don't specify class, you can put anything inside l
        ArrayList l = new ArrayList();
        l.add("pqres");
        l.add(1);
        l.add(true);
        l.add(4.67);
        l.add((1));
        System.out.println(l); // [pqres, 1, true, 4.67, 1]


        System.out.println(l.indexOf(4.67)); // 3
        System.out.println(l.lastIndexOf(1)); // 4
        System.out.println(l.isEmpty()); // false
    }


}
