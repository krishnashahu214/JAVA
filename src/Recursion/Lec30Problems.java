package Recursion;

public class Lec30Problems {

    static int kmultiples(int num, int k){
        if (k == 0){
            return 0;
        }
        int ans = kmultiples(num, k-1) + num;
        if (k != 1)System.out.print(", ");
        System.out.print(ans);
        return ans;
    }

    static void kmultiplesmam(int num, int k){
        // base case
        if (k == 1){
            System.out.print(num);
            return;
        }
        // Recursive work
        kmultiplesmam(num, k-1);
        // Self work
        System.out.print(", "+num * k);
    }

    static int SumNumbersAlternateSigns(int n){
        // Base case
        if (n == 0) return 0;
        // Recursive work
        int ans = SumNumbersAlternateSigns(n - 1);
        // Self work
        if (n % 2 == 1) ans = ans + n;

        if (n % 2 == 0) ans = ans - n;

        return ans;
    }

    static int SumNumbersAlternateSignsMAM(int n){
        // Base case
        if (n == 0) return 0;
        // Recursive work
        // Self work
        if (n % 2 == 0) {
            return SumNumbersAlternateSigns(n - 1) - n;
        }
        else {
            return SumNumbersAlternateSigns(n - 1) + n;
        }
    }

    static void main(String[] args) {
//        int ans = kmultiples(12, 5);   // my method for finding k multiples

//        kmultiplesmam(12,5);    // mam's method for finding k multiples

//        int ans = SumNumbersAlternateSigns(5);   // my method for finding sum of numbers by applying alternate + - sign
//        System.out.println(ans);

        int ans = SumNumbersAlternateSignsMAM(5);    //  mam's method for finding sum of numbers by applying alternate + - sign
        System.out.println(ans);


    }
}
