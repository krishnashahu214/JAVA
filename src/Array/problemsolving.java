package Array;

class maxofarray{

    public maxofarray(){
        System.out.println("Constructor created"); // ye constructor hai jo har waqt run hota hai jab class ko call karte hai
    }
    void Max() {  // ye method hai agar iska output chahiye toh isko call karna padta hai
        int arr[] = {1, 5, 3};
        int max = 0;
        for (int i = 0; i <= arr.length - 1; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}

class returnindex{
    int ans(){
        int arr[] = {1,5,3,5};
        int x = 5;
        int y = -1;
        for(int i = 0; i < arr.length; i++){
            if(arr[i]==x){
                y = i;
                break;
            }
        }
        return y;
    }
}





public class problemsolving {
    static void main(String[] args) {
        maxofarray obj1 = new maxofarray(); // maxofarray ka boject banaya
        obj1.Max(); // fir usko call kiya


        returnindex obj2 = new returnindex();
        System.out.println(obj2.ans());

    }
}
