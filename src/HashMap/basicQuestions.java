package HashMap;
import java.util.HashMap;
import java.util.Map;

public class basicQuestions {

    static void question1 (int arr []) {
        Map <Integer, Integer> mp = new HashMap<>();
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            Integer a = mp.get(arr[i]);
            if (a==null) a = 0;
            mp.put(arr[i], a+1);
        }
//        System.out.println(mp.entrySet());
        int max = 0;
        int maxKey = -1;
        for (int i = 0; i < n; i++) {
            if (mp.get(arr[i]) > max) {
                max = mp.get(arr[i]);
                maxKey = arr[i];
            }
        }
        System.out.printf("%s has max frequency of %d\n", maxKey, max);
    }

    static void question1MAM (int arr []) {
        Map <Integer, Integer> mp = new HashMap<>();

        for (var el : arr) {
            if (!mp.containsKey(el)) {
                mp.put(el,1);
            }
            else {
                mp.put(el,mp.get(el)+1);
            }
        }
//        System.out.println(mp.entrySet());

        int max = 0;
        int maxKey = -1;
        for (var el : arr) {
            if (mp.get(el) > max){
                max = mp.get(el);
                maxKey = el;
            }
        }
        System.out.printf("%s has max frequency of %d\n", maxKey, max);

//        for (var key : mp.keySet()) {
//            if (mp.get(key) > max){
//                max = mp.get(key);
//                maxKey = key;
//            }
//        }
//        System.out.printf("%s has max frequency of %d\n", maxKey, max);
//
//        for (var key : mp.entrySet()) {
//            if (key.getValue() > max){
//                max = key.getValue();
//                maxKey = key.getKey();
//            }
//        }
//        System.out.printf("%s has max frequency of %d\n", maxKey, max);

    }

    static void main(String[] args) {
        int arr [] = {1,4,2,5,1,4,4,6,4,4,4,6,2,2};
        question1(arr);
        question1MAM(arr);

    }
}
