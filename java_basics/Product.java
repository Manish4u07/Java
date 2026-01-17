import java.util.*;
public class Product {
    public static void main(String [] args){
        Scanner sc =  new Scanner(System.in);
        System.out.print("Etner first number:");
        int a = sc.nextInt();
        System.out.print("Enter second number:");
        int b = sc.nextInt();
        System.out.println("Product of numbers is:"+a*b);
        sc.close();
    }    
}
