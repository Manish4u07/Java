public class Pairsofarray {
    public static void arraypairs(int arr[]){
        int l=arr.length;
        int t=0;
        for(int i=0;i<l;i++){
            for(int j=i+1;j<l;j++){
                System.out.print("("+arr[i] + "," + arr[j]+")");
                t++;
            }
            System.out.println(" ");
        }
        System.out.println("Total pairs :"+ t);
    }

    public static void main(String[] args) {
        int arr[] = { 2, 5, 9, 3, 5, 8, 7 };
        arraypairs(arr);
    }
}
