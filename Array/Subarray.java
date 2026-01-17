public class Subarray {
    public static void subarray(int arr[]) {
        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            int start = i;
            for (int j = i; j < arr.length; j++) {
                int end = j;
                int sum = 0;

                for (int k = start; k <= end; k++) {
                    System.out.print(arr[k] + " ");
                    sum += arr[k];  // add element to sum
                }

                System.out.println(" -> Sum of subarray: " + sum);
                total++;
            }
            System.out.println();
        }
        System.out.println("Total subarrays: " + total);
    }

    public static void main(String[] args) {
        int array[] = {3, 4, 6, 5, 3};
        subarray(array);
    }
}
