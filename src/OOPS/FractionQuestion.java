package OOPS;

public class FractionQuestion {

    public static Fraction divide(Fraction f1, Fraction f2){
        int numerator = f1.num * f2.den;
        int denominator = f2.num * f1.den;
        Fraction ans = new Fraction(numerator, denominator);
        return ans;
    }

    public static Fraction subtract(Fraction f1, Fraction f2){
        int numerator = (f1.num * f2.den) - (f2.num* f1.den);
        int denominator = f1.den * f2.den;
        Fraction ans = new Fraction(numerator,denominator);
        return ans;
    }

    public static Fraction multiply(Fraction f1, Fraction f2){
        int numerator = (f1.num * f2.num);
        int denominator = f1.den * f2.den;
        Fraction ans = new Fraction(numerator,denominator);
        return ans;
    }

    public static Fraction add(Fraction f1, Fraction f2){
        int numerator = (f1.num * f2.den) + (f2.num* f1.den);
        int denominator = f1.den * f2.den;
        Fraction ans = new Fraction(numerator,denominator);
        return ans;
    }

    public static void add2(Fraction f1, Fraction f2){
        f1.num = (f1.num * f2.den) + (f2.num* f1.den);
        f1.den = f1.den * f2.den;
        f1.simplify();
    }

    public static int gcd(int num, int den){
        int min = Math.min(num,den);
        for (int i = min; min > 0; i--){
            if (num % i == 0 && den % i == 0) return i;
        }
        return 0;
    }

    public static class Fraction {
        int num;
        int den;


        public Fraction (int num, int den){
            this.num = num;
            this.den = den;
            simplify();
        }

//        public void add2(Fraction f1, Fraction f2){
//            f1.num = (f1.num * f2.den) + (f2.num* f1.den);
//            f1.den = f1.den * f2.den;
//            simplify();
//        }


        public void simplify(){
            int hcf = gcd(num,den);
            if (hcf == 0) {
                num = 0;
                den = 1;
            }
            else {
                num /= hcf;
                den /= hcf;
            }
        }


    }

    static void main(String[] args) {
        Fraction f1 = new Fraction(1,3);
//        f1.simplify();
//        System.out.println(f1.num + "/" + f1.den);
//
        Fraction f2 = new Fraction(5,3);
//        f2.simplify();
//        System.out.println(f2.num + "/" + f2.den);
//
        Fraction ans = add(f1,f2);
        System.out.println(ans.num + "/" + ans.den);
//
//        Fraction ans1 = multiply(f1,f2);
//        System.out.println(ans1.num + "/" + ans1.den);
//
        Fraction ans2 = subtract(f2,f1);
        System.out.println(ans2.num + "/" + ans2.den);

        add2(f1,f2);
        System.out.println(f1.num + "/" + f1.den);

        Fraction ans5 = divide(f1,f2);
        System.out.println(ans5.num + "/" + ans5.den);

    }
}
