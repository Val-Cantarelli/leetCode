package leetCode.binary_search;

public class BinarySearch {
    public int search(int[] nums, int target) {

        return helperSearch(nums,target,0,nums.length-1);

    }
    private int helperSearch(int [] nums, int target, int start, int end) {
        if (start > end) return -1;
        int mid = start + (end - start)/ 2;
        if (target == nums[mid]) return mid;
        if (target > nums[mid]) return helperSearch(nums, target, mid + 1, end);

        return helperSearch(nums, target, start, mid-1);


    }

    static void main() {
        int [] nums = {1,2,3,4,5,6,7,8,9};
        int target = 2;
        System.out.println(new BinarySearch().search(nums,target));
    }
}
