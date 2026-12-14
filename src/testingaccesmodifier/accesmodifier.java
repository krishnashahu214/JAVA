package testingaccesmodifier;

 public class accesmodifier {

     String ans = "This can be accessed";

     public accesmodifier() {
     }

     void printfromclass () {
        System.out.println(ans);
    }

    static void main(String[] args) {
        accesmodifier obj1 = new accesmodifier();
        obj1.printfromclass();
        outsidepublicclass obj = new outsidepublicclass();
        obj.outsidetheclass();
    }
}
class outsidepublicclass{
    void outsidetheclass(){
        accesmodifier obj = new accesmodifier();
        System.out.println(obj.ans);
    }
}


