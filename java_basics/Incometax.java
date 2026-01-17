import java.util.Scanner;
public class Incometax {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Income:");
        float Inc=sc.nextFloat();
        if (Inc <500000){
            System.out.println("No tax applied ");
        }
        else if (Inc>=500000&&Inc<1000000){
            System.out.println("Calculated tax:"+Inc*0.20);
        }
        else {
            System.out.println("Calculated tax:"+Inc*0.30);
        }
        sc.close();
    }
}