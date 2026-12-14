package testingaccesmodifier;
import testingaccesmodifier.accesmodifier.*;
public class amodifier2 {  // Non child
    static void main(String[] args) {
        accesmodifier obj = new accesmodifier();
        System.out.println(obj.ans);
        childamodifier obj2 = new childamodifier();
        obj2.outpackchildmodi();
    }
}
class childamodifier extends accesmodifier{
    void outpackchildmodi(){
        accesmodifier obj2 = new accesmodifier();
        System.out.println(obj2.ans);
    }
}
