class RationalNumbers{
    private int numerator;
    private int denominator;

    public RationalNumbers(int numerator, int denominator){
        this.numerator = numerator;
        this.denominator = denominator;
    }
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temporary = b;
            b = a % b;
            a = temporary;
        }
        return a;
    }
    // simplify method
    public void simplify() {
        int gcd = gcd(Math.abs(numerator), Math.abs(denominator));
        numerator = numerator / gcd;
        denominator = denominator / gcd;
    }
    public int getNumerator(){
        return numerator;
    }
    public int getDenominator(){
        return denominator;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}
class addition {
        public static RationalNumbers add(RationalNumbers r1, RationalNumbers r2) {
            int num = (r1.getNumerator() * r2.getDenominator() + r2.getNumerator() * r1.getDenominator());
            int den = r1.getDenominator() * r2.getDenominator();
//            return (new RationalNumbers(num, den));
            RationalNumbers result = new RationalNumbers(num,den);
            result.simplify();
            return result;
        }
    }

    class subtraction {
        public static RationalNumbers subtract(RationalNumbers r1, RationalNumbers r2) {
            int num = r1.getNumerator() * r2.getDenominator() - r2.getNumerator() * r1.getDenominator();
            int den = r1.getDenominator() * r2.getDenominator();
//            return (new RationalNumbers(num, den));
            RationalNumbers result = new RationalNumbers(num,den);
            result.simplify();
            return result;
        }
    }

    class Multiplication {
        public static RationalNumbers multiply(RationalNumbers r1, RationalNumbers r2) {
            if (r1.getDenominator() == 0 || r2.getDenominator() == 0) {
                System.out.println("Please Enter a Valid Number");
            }
            int num = r1.getNumerator() * r2.getNumerator();
            int den = r1.getDenominator() * r2.getDenominator();
//            return (new RationalNumbers(num, den));
            RationalNumbers result = new RationalNumbers(num,den);
            result.simplify();
            return result;
        }
    }

    class Division {
        public static RationalNumbers divide(RationalNumbers r1, RationalNumbers r2) {
            if (r1.getDenominator() == 0 || r2.getDenominator() == 0) {
                System.out.println("Please enter valid number");
            }
            int num = r1.getNumerator() * r2.getDenominator();
            int den = r1.getDenominator() * r2.getNumerator();
//            return (new RationalNumbers(num, den));
            RationalNumbers result = new RationalNumbers(num,den);
            result.simplify();
            return result;
        }
    }

    class Operations {
        public void run() {

            RationalNumbers r1 = new RationalNumbers(24, 36);
            RationalNumbers r2 = new RationalNumbers(10, 15);

            addition a = new addition();
            System.out.println("The addition of the Rational Numbers are:" + a.add(r1, r2));

            subtraction s = new subtraction();
            System.out.println("The difference of the Rational Numbers is:" + s.subtract(r1, r2));

            Multiplication m = new Multiplication();
            System.out.println("The product of the Rational Numbers is:" + m.multiply(r1, r2));

            Division d = new Division();
            System.out.println("The division of the Rational Numbers is:" + d.divide(r1, r2));

        }
    }


    public class Main {
        public static void main(String[] args) {
            Operations p = new Operations();
            p.run();
        }
    }

