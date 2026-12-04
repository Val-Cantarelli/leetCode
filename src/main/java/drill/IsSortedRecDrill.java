package drill;

public class IsSortedRecDrill {
    public boolean isSorted(int[] nums) {
        return isSortedHelper(nums, 0);

    }
// 1,2,3
    private boolean isSortedHelper(int[] nums, int i) {
        if(i >= nums.length-1) return  true;
        if( nums[i] > nums[i+1]) return  false;
        return isSortedHelper(nums, i+1);
    }
}
