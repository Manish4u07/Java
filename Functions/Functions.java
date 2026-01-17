import java.util.*;

public class Functions {
    public static int sum(int n1, int n2) {
        int sum = n1 + n2;
        return sum;
    }

    public static int sum(int n1, int n2, int n3) {
        int sum = n1 + n2 + n3;
        return sum;
    }

    public static int product(int n1, int n2) {
        int pro = n1 * n2;
        return pro;
    }

    public static int factorial(int n) {
        int f = 1;
        for (int i = 1; i <= n; i++) {
            f = f * i;
        }
        return f;
    }

    public static int Bc(int n, int r) {
        int nr = factorial(n - r);
        n = factorial(n);
        r = factorial(r);
        int bc = n / (r * nr);
        return bc;
    }

    // public static boolean prime(int n) {
    //     boolean isprime = true;
    //     if(n==2){
    //         return true;
    //     }
    //     for (int i = 2; i <= n - 1; i++) {
    //         if (n % i == 0) {
    //             isprime = false;
    //             break;
    //         }
    //     }
    //     return isprime;
    // }
    public static boolean prime(int n){
        if(n==2){
            return true;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void primesrange(int n){
        for(int i=2;i<=n;i++){
            if(prime(i)){
                System.out.print(i+" ");
            }
        }
    }
    public static void main(String[] args) {
        int a = 6;
        int b = 4;
        int s = sum(a, b);
        System.out.println("Sum of a and b is :" + s);
        System.out.println(sum(2, 4, 5));
        int p = product(a, b);
        System.out.println("Product of a and b is: " + p);
        System.out.println("Factorial of 6: " + factorial(6));
        int bc = Bc(a, b);
        System.out.println("Binomial coefficient of a and b is:" + bc);
        System.out.println("Prime number: " + prime(7));
        System.out.println("Prime numbers: " );
        primesrange(20);
    }
}