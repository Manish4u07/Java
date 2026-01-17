public class Rhombus {

    public static void Solid_rhombus(int n) {
        for (int i = 1; i <= n; i++) {
            // Space
            for (int j = n; j >= i; j--) {
                System.out.print(" ");
            }
            // Star
            for (int j = 1; j <= n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void Hollow_rhombus(int n) {
        for (int i = 1; i <= n; i++) {
            // space
            for (int j = 1; j <= (n - i); j++) {
                System.out.print(" ");
            }
            for (int s = 1; s <= n; s++) {
                if (i == 1 || i == n || s == 1 || s == n) {
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Hollow_rhombus(5);
    }
}