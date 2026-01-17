import java.util.Scanner;
public class Area {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius of the circle:");
        int r= sc.nextInt();
        float Area=3.14f*r*r;
        System.out.println("The area of circle is:"+Area);
        sc.close();
    }
}
