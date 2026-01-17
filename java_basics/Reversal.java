import java.util.Scanner;

public class Reversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int i = 0;  // Declare i before loop
        int rev = 0; // Initialize rev

        while (i <= n) {
            int digit = n % 10;  // Extract last digit
            rev = rev * 10 + digit;  // Build reversed number
            n /= 10;  // Remove last digit
        }

        System.out.println("Reversed Number: " + rev);
        sc.close();
    }
}
