//Problem: 217.Contains Duplicates
//Pattern: HashSet
//Time:O(n)
//Space:O(n)

package Arrays;

import java.util.HashSet;
import java.util.Set;

public class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for(int num : nums){
            if(seen.contains(num)){
                return true;
            
            }
            seen.add(num);
        } 
    return false;    
    }
} 
    

