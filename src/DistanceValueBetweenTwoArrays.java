import java.util.Arrays;

public class DistanceValueBetweenTwoArrays {
    // Brute force -> T.C=O(m*n)
//    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
//        boolean flag;
//        int count = 0;
//        for(int ele : arr1){
//            flag = true;
//            for(int ele2 : arr2){
//                if(Math.abs(ele - ele2) <= d){
//                    flag = false;
//                    break;
//                }
//            }
//            if(flag) count++;
//        }
//
//        return count;
//    }

    //Using Binary Search, T.C=O(mlog(n))
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {

        Arrays.sort(arr2);
        int count = 0;
        for(int ele : arr1){
            if(isValid(ele,arr2,d)) count++;
        }
        return count;
    }

    private boolean isValid(int x,int[] arr,int d){
        int lo = 0;
        int hi = arr.length-1;

        while(lo <= hi){
            int mid = lo + (hi-lo)/2;
            if(arr[mid] == x) return false; // difference <= d;
            else if(arr[mid] > x) hi = mid - 1;
            else lo = mid+1;
        }

        boolean valid = true;
        if(lo < arr.length){
            if(Math.abs(arr[lo] - x) <= d) valid = false;
        }

        if(hi >= 0){
            if(Math.abs(arr[hi] - x) <= d) valid = false;
        }

        return valid;
    }
}
