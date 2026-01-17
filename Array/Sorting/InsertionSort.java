public class InsertionSort {
    public static void insertionSort(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            int cur = nums[i];
            int prev = i - 1;
            while (prev >= 0 && nums[prev] > cur) {
                nums[prev + 1] = nums[prev];
                prev--;
            }
            nums[prev + 1] = cur;
        }
    }
    public static void main(String[] args) {
        int arr[] = { 5, 8, 6, 3, 2, 1, 4, 7, 9, 3 };
        insertionSort(arr);
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
