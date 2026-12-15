package drill;

public class IsSortedDrill04 {
    public boolean isSorted(int[] nums) {
        return helperIsSortedDrill04(nums, 0);
    }
    private boolean helperIsSortedDrill04(int[] nums,int  index ){
        if(index >= nums.length-1) return  true;
        if(nums[index] > nums[index+1]) return  false;
        return helperIsSortedDrill04(nums,index+1);
    }

    static void main() {
        int[] arr = {0};
        System.out.println(new IsSortedDrill04().isSorted(arr));
    }
}
