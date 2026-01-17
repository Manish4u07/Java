import java.util.*;

public class LargestOfArray {
    public static void getLargest(int arr[]) {
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (largest < arr[i]) {
                largest = arr[i];
            }
            if (smallest > arr[i]) {
                smallest = arr[i];
            }
        }

        System.out.println("Largest of the array: " + largest);
        System.out.println("Smallest of the array: " + smallest);
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 6, 4, 7, 3, 5 };
        getLargest(arr);
    }
}
