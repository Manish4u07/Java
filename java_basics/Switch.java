import java.util.Scanner;
public class Switch {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int a=2;
        switch(a){
            case 1:
            System.out.println("Yo");
            case 2:
            System.out.println("Yo Yo");
            break;
            case 3:
            System.out.println("Yo Yo Yo");
            break;
            default :System.out.println("Yo Yo Hunny singh");
        }
        sc.close();
    }    
}
