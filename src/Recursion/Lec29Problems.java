package Recursion;

public class Lec29Problems {

    static int sumofintegers(int n){
        // base case
        if (n >= 0 && n <= 9){
            return n;
        }
        // recursive call && self work
        return sumofintegers(n / 10) + n % 10;
    }

    static int countofdigit(int n){
        // base case
        if (n >= 0 && n <= 9) return 1;
        // recursive call && self work
        return countofdigit(n/10) + 1;
    }

    static int PraisetoQ(int p, int q){
        // base case
        if (q == 0) {
            return 1;
        }
        // recursive call && self work
        return p * PraisetoQ(p, q-1);

    }

    static int betterapproachPtoQ(int p, int q){
        if (q == 0) return 1;
        int smallpow = betterapproachPtoQ(p, q/2);
        if (q % 2 == 0) {
            return smallpow * smallpow;
        }
        return smallpow * smallpow * p;

    }



    static void main(String[] args) {

//        int ans = sumofintegers(-54321);   // sum of numbers in an integer
//        System.out.println(ans);

//        int ans = countofdigit(1234975390);  // count of numbers in an integer
//        System.out.println(ans);

//        int ans = PraisetoQ(2,5);
//        System.out.println(ans);

        int ans = betterapproachPtoQ(2,4);
        System.out.println(ans);

    }
}
