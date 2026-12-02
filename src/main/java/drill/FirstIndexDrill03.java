package drill;

public class FirstIndexDrill03 {
    public int firstIndex(int[] nums, int target){
        return helperFirstIndexDrill03(nums, target, 0);
    }

    private int helperFirstIndexDrill03(int[] nums, int target, int index){
        if(index == nums.length) return -1;
        if(nums[index] == target) return index;
        return helperFirstIndexDrill03(nums,target, index +1);
    }
}
