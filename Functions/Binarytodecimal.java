public class Binarytodecimal {
    public static void bintodec(int binnum) {
        int pow = 0;
        int decnum = 0;
        int mynum = binnum;

        while (binnum > 0) {
            int last = binnum % 10;
            decnum = decnum + (last * (int) Math.pow(2, pow));

            pow++;
            binnum = binnum / 10;
        }
        System.out.println("Decimal of " + mynum + " =" + decnum);
    }

    public static void dectobin(int n) {
        int pow = 0;
        int binnum = 0;

        while (n > 0) {
            int rem = n % 2;
            binnum = binnum + (rem * (int)Math.pow(10, pow));

            pow++;
            n=n/2;
        }
        System.out.println(binnum);
    }

    public static void main(String[] args) {
        bintodec(10101001);
        dectobin(7);
    }
}
