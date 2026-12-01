package drill;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecSequenceDrill02 {
    public int longestConsecutiveSequenceDrill02(int[] nums){
        // Create a set from nums
        Set<Integer> setNums = new HashSet<>();
        for (int num:nums) setNums.add(num);
        // Initiate longest
        int longestSequence = 0;


        for (int elemSet:setNums){
            int currentSequence = 1;
            if(setNums.contains(elemSet + 1) && !setNums.contains(elemSet-1)){

                for (int i = 1; i < setNums.size(); i++){
                    if(setNums.contains(elemSet + i)) currentSequence++;
                    else break;
                }

            }longestSequence = Math.max(currentSequence,longestSequence);
        }


        return  longestSequence;
    }
}
