import java.util.*;

public class Binarysearch {

    public static int getsearch(int arr[], int key) {
        int start = 0;
        int end = arr.length - 1;
        int mid = (start + end) / 2;
        while (start <= end) {
            if (arr[mid] == key) {
                return mid;
            }
            if (arr[mid] > key) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
            mid = (start + end) / 2;
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = { 2, 4, 6, 8, 10, 12, 14 };
        int key = 10;
        int c = getsearch(arr, key);
        if (c == -1) {
            System.out.println("key not found");
        } else {
            System.out.println("Key found at index: " + c);
        }
    }
}
