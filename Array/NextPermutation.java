public class NextPermutation {

    public static void nextPermutation(int[] nums) {
        int n = nums.length;
        int i = n - 2;// to access second last element
        while (i >= 0 && nums[i] >= nums[i + 1]) {// to tranverse from last
            i--;
        }

        if (i >= 0) {
            int j = n - 1;
            while (j >= 0 && nums[j] <= nums[i]) {// to again transverse from last element
                j--;
            }

            swap(nums, i, j);// swap the number
        }
        reverse(nums, i + 1, n - 1);// to reverse the remaining element
    }

    // swap function
    public static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    // reverse function
    public static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int arr[] = { 5, 9, 6, 4, 7, 3, 2 };
        nextPermutation(arr);
        for (int p : arr) {
            System.out.print(p+ " ");
        }
    }
}
