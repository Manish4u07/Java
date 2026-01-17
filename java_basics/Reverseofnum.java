import java.util.Scanner;

public class Reverseofnum {
    public static void main(String [] args ) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            int ld=n%10;
            System.out.print(ld+" ");
            n/=10;
        }
        sc.close();
    }
}
