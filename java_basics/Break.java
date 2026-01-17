import java.util.Scanner;

public class Break {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 1;
        while (i > 0) {
            System.out.print("Enter a number:");
            int n = sc.nextInt();
            System.out.println(n);
            if (n % 10 == 0) {
                break;
            }
            i++;
        }
        sc.close();
    }
}
