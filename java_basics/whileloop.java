import java.util.Scanner;
public class whileloop {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n:");
        int n=sc.nextInt();
        int sum =0;
        int i=1; 
        while(i<=n){
            sum=sum+i;
            i++;
        }
        System.out.println("The sum of all natural numbers:"+sum);
        sc.close();
    }
}