package Dec;

public class Dec8 {
    //Brute force , Getting TLE
//    public int minimumAverageDifference(int[] nums) {
//        int n = nums.length;
//        if (n == 0)
//            return 0;
//        int min = Integer.MAX_VALUE;
//        int idx = 0;
//        for (int i = 0; i < n; i++) {
//            int leftAvg = 0;
//            int rightAvg = 0;
//            int sum = 0;
//            for (int j = 0; j < i + 1; j++) {
//                sum += nums[j];
//            }
//            leftAvg = sum / (i + 1);
//            sum = 0;
//            for (int k = i + 1; k < n; k++) {
//                sum += nums[k];
//            }
//            // int rightAvg = sum / (n-i-1);
//            if (i != n - 1) {
//                rightAvg = sum / (n - i - 1);
//            }
//            int diff = Math.abs(leftAvg - rightAvg);
//            if (diff < min) {
//                min = diff;
//                idx = i;
//            }
//        }
//        return idx;
//    }


    //Running Sum
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if (n == 0)
            return 0;
        long min = Integer.MAX_VALUE;
        int idx = 0;

        long sum1 = 0;
        long sum2 = 0;
        for(int ele : nums){
            sum2 += ele;
        }
        int l = 0;

        while(l<n){
            sum1 = sum1 + nums[l];
            long leftAvg = sum1/(l+1);
            sum2 = sum2 - nums[l];
            long rightAvg  = 0;
            if(l != n-1){
                rightAvg = sum2 / (n-l-1);
            }

            long diff = Math.abs(leftAvg - rightAvg);
            if(diff < min){
                min = diff;
                idx = l;
            }
            l++;
        }
        return idx;
    }
}
