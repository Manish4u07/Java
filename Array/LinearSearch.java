public class LinearSearch {
    public static int getsearch(int arr[], int key) {
        for (int i = 0; i < arr.length; i++) {
            if (key == arr[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static void main(String[] args) {
        int arr[] = { 9, 5, 7, 5, 3, 8, 4, 5 };
        int key = 7;
        int res=getsearch(arr, key);
        if ( res== -1)
            System.out.println("Not found");
        else
        System.out.println("Element found at index " + res);
    }
}
