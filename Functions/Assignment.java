public class Assignment {
    public static void average(int n1, int n2, int n3) {
        int avg = (n1 + n2 + n3) / 3;
        System.out.println("The average of " + n1 + "," + n2 + "," + n3 + " is: " + avg);
    }

    public static boolean IsEven(int n) {
        if (n % 2 == 0) {
            return true;
        }
        return false;
    }

    public static void Even(int n) {
        if (IsEven(n)) {
            System.out.println(n + " is a Even number");
        }
        System.out.println(n + " is not a Even number");
    }

    public static boolean IsPallindrome(int n) {
        int reverse = 0;
        int p = n;

        while (p != 0) {
            int rem = p % 10;
            reverse = reverse * 10 + rem;
            p = p / 10;
        }
        if (n == reverse) {
            return true;
        } else {
            return false;
        }
    }

    public static void Sumofdigit(int n) {
        int lastdigit = 0;
        int sum = 0;

        while (n > 0) {
            lastdigit = n % 10;
            sum += lastdigit;
            n /= 10;
        }
        System.out.println("Sum of digit is :"+sum);
    }

    public static void main(String[] args) {
        average(5, 8, 6);
        Even(8);
        int n = 555;
        if (IsPallindrome(n)) {
            System.out.println("Number :" + n + " is a pallindrome");
        } else {
            System.out.println("Number: " + n + " is not a pallindrome");
        }

        Sumofdigit(54);
    }
}
