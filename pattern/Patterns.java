// // public class Patterns {
// //     public static void main(String[] args) {
// //         for(int i=1;i<=5;i++){
// //             for(int j=1;j<=i;j++){
// //                 System.out.print("*");
// //             }
// //             System.out.println();
// //         }
// //     }    
// // }
// public class Patterns{
//     public static void main(String[] args) {
//         for(int i=1;i<=4;i++){
//             for(int j=4;j>=i;j--){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }
public class Patterns {
    public static void main(String[] args) {
        int n = 5;
        for (int line = 1; line <= n; line++) {
            for (int space = 1; space <= n - line; space++) {
                System.out.print(" ");
            }
            for (int i = 1; i <= line; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}