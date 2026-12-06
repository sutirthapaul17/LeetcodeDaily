public class MinMovesToEqualArrayElementsIII {

    public int minMoves(int[] nums) {
        int n = nums.length;
        int max = 0;
        int sum = 0;
        for(int ele : nums){
            sum+=ele;
            max = Math.max(ele,max);
        }
        return max*n - sum;
    }

//    public int minMoves(int[] nums) {
//        int n = nums.length;
//        int max = 0;
//        int moves = 0;
//        for(int ele:nums){
//            max = Math.max(ele,max);
//        }
//
//        for(int ele:nums){
//            moves += (max-ele);
//        }
//        return moves;
//    }
}
