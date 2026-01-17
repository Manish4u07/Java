public class BubbleSort {
    public static void bubbleSort(int[] nums) {
        int n = nums.length - 1;

        for (int i = 0; i < n; i++) {
            boolean swapped = false;
            for (int j = 0; j < n; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped)
                break;
        }
    }

    public static void main(String[] args) {
        int arr[] = { 5, 8, 6, 3, 2, 1, 4, 7, 9, 3 };
        bubbleSort(arr);
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
