import java.util.Scanner;

public class Continue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter a number:");
            int n = sc.nextInt();
            if (n % 10 == 0) {
                continue;
            } else {
                System.out.println(n);
            }
        }
    }
}
