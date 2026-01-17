public class SelectionSort {
    public static void selectionSort(int [] nums){
        int n=nums.length-1;
        for(int i=0;i<n;i++){
            int min=i;
            for(int j=i+1;j<=n;j++){
                if(nums[min]>nums[j]){
                    min=j;
                }
                //swap
                int temp=nums[min];
                nums[min]=nums[i];
                nums[i]=temp;
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = { 5, 8, 6, 3, 2, 1, 4, 7, 9, 3 };
        selectionSort(arr);
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
