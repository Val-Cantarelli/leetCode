package drill;

public class MaxElemDrill {
    public int findMax(int[] nums) {
        return helperFindMax(nums,0);

    }
    private int helperFindMax(int[] nums, int index){
        if(index == nums.length-1) return nums[index];

        return Math.max(nums[index], helperFindMax(nums,index+1));
    }

    static void main() {
        int [] nums = {3,7,4,2,9,22};
        System.out.println(new MaxElemDrill().findMax(nums));
    }
}
