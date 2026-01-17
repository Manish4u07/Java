import java.util.Scanner;
public class Areaofsqaure {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the side of sqaure:");
        int s = sc.nextInt();
        System.out.println("Area of sqaure is:"+s*s);
        sc.close();
    }
}
