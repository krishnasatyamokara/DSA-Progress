import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        
        for (int k = 0; k < nums.length - 2; k++) {
            // Skip duplicate elements for the first number
            if (k > 0 && nums[k] == nums[k - 1]) continue;
            
            // Optimization: if the smallest number is > 0, sum can never be 0
            if (nums[k] > 0) break;
            
            int i = k + 1;
            int j = nums.length - 1;
            
            while (i < j) {
                int sum = nums[k] + nums[i] + nums[j];
                
                if (sum == 0) {
                    ans.add(Arrays.asList(nums[k], nums[i], nums[j]));
                    
                    while (i < j && nums[i] == nums[i + 1]) i++;
                    while (i < j && nums[j] == nums[j - 1]) j--;
                    
                    i++;
                    j--;
                } else if (sum > 0) {
                    j--;
                } else {
                    i++;
                }
            }
        }
        
        return ans;
    }
}
