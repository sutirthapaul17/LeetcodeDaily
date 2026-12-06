import java.util.Arrays;

public class MinMovesToEqualArrayElementsII {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int median = nums[n/2];
        int moves = 0;
        for(int ele : nums){
            moves += Math.abs(ele - median);
        }
        return moves;
    }
}
