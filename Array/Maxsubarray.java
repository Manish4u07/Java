public class Maxsubarray {
    public static void maxsubarraysum(int arr[]) {
        int currsum = 0;
        int Maxsum = Integer.MIN_VALUE;

        for (int i = 0; i <= arr.length; i++) {
            int start = i;
            for (int j = i; j < arr.length; j++) {
                int end = j;
                currsum = 0;
                for (int k = start; k <= end; k++) {
                    currsum += arr[k];
                }
                System.out.println(currsum);
                if (Maxsum < currsum) {
                    Maxsum = currsum;
                }
            }
        }
        System.out.print("Max sum :" + Maxsum);
    }

    // prefix sum
    public static void maxsubarray_sum(int nums[]) {
        int currsum = 0;
        int Maxsum = Integer.MIN_VALUE;
        int prefix[] = new int[nums.length];

        prefix[0] = nums[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            int start = i;
            for (int j = i; j < nums.length; j++) {
                int end = j;
                currsum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];

                if (currsum > Maxsum) {
                    Maxsum = currsum;
                }
            }
        }
        System.out.println("Max subarray sum:" + Maxsum);
    }

    // kadaens algorithm
    public static void kadanes(int nums[]) {
        int cs = 0;
        int ms = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (cs + nums[i] > nums[i]) {
                cs = cs + nums[i];
            }else{
                cs=nums[i];
            }

            if (ms < cs) {
                ms = cs;
            }

        }
        System.out.println("Max subarray sum:" + ms);
    }

    public static void main(String[] args) {
        int ar[] = { 2, 4, 6, 8, 10 };
        kadanes(ar);
    }
}
