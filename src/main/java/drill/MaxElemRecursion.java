package drill;

public class MaxElemRecursion {
    public int maxElement(int[] nums) {
        return helperMaxElement(nums, 0);

    }
    private int helperMaxElement(int [] nums, int index){
        if(index >= nums.length-1) return nums[index];
        return Math.max(helperMaxElement(nums, index+1), nums[index]);
    }

    static void main() {
        int [] nums = {3, 8, 2, 10, 5};
        System.out.println(new MaxElemRecursion().maxElement(nums));
    }
}
