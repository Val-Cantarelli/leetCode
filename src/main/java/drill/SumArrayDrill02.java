package drill;

public class SumArrayDrill02 {
    public int sumArrDrill02(int[] nums){
        return helperSumArrDrill02(nums,0);
    }

    private int helperSumArrDrill02(int [] nums, int index){
        if(index >= nums.length) return 0;
        return helperSumArrDrill02(nums,index + 1) + nums[index];
    }

    static void main() {
        int [] nums = {-4,-1};
        System.out.println(new SumArrayDrill02().sumArrDrill02(nums));
    }
}
