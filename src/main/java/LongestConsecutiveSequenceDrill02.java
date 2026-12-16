import java.util.HashSet;

import java.util.Set;

public class LongestConsecutiveSequenceDrill02 {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int longestSeq = 0;
        for (int num:nums){set.add(num);}

        for (int elem:set){
            if(!set.contains(elem-1)){
                int currentLongestSeq = 1;
                for (int i = 1; i < nums.length; i++) {
                    if(set.contains(elem + i)) currentLongestSeq++;
                    else{
                        break;
                    }
                }
                longestSeq = Math.max(currentLongestSeq,longestSeq);
            }
        }
        return longestSeq;
    }

    static void main() {
        int [] nums = {100, 4, 200, 1, 3, 2};
        System.out.println(new LongestConsecutiveSequenceDrill02().longestConsecutive(nums));
    }
}
