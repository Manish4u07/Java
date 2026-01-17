import java.util.Scanner;

public class Costofitems {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float pen = 10;
        float pencil=10;
        float eraser=5;
        System.out.println("Enter the number of pen:");
        float no_pen = sc.nextFloat();
        System.out.println("Enter the number of pencil:");
        float no_pencil = sc.nextFloat();
        System.out.println("Enter the number of eraser:");
        float no_eraser=sc.nextFloat();
        float bill=(no_pen*pen)+(no_pencil*pencil)+(no_eraser*eraser);
        float gst=(bill*18)/100;
        float total_bill=bill+gst;
        System.out.println("Your bill is:"+ total_bill);
        sc.close();
    }
}
