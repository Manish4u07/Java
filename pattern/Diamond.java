public class Diamond {
    public static void diamond(int n){
        int con=0;
        for(int i=1;i<=n;i++){
            // Space
            for(int s=1;s<=n-i;s++){
                System.out.print(" ");
            }
            // stars
            for(int j=1;j<=i+con;j++){
                System.out.print("*");
            }
            // // Another way to print stars
            // for(int j=1;j<=(2*i)-1;j++){
            //     System.out.print("*");
            // }
            con++;
            System.out.println();
        }
        // another half
         con=n-1;
         for(int i=n;i>=1;i--){
            // Space
            for(int s=1;s<=n-i;s++){
                System.out.print(" ");
            }
            // stars
            for(int j=1;j<=i+con;j++){
                System.out.print("*");
            }
            con--;
            System.out.println();
        }
    }
    public static void main(String[] args) {
        diamond(4);
    }
}
