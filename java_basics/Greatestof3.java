import java.util.Scanner;

public class Greatestof3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number:");
        int a = sc.nextInt();
        System.out.print("Enter Second number:");
        int b = sc.nextInt();
        System.out.print("Enter third number:");
        int c = sc.nextInt();
        if (a>b&&a>c){
            System.out.print("First number is largest:"+a);  
        }
        else if (b>c){
            System.out.print("Second number is largest:"+b); 
        }
        else{
            System.out.print("Third number is largest:"+c); 
        }
        sc.close();
    }
}
