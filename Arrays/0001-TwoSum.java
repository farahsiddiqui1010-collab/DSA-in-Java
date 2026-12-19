// LeetCode 1: Two Sum
class Solution {
    public int[] twoSum(int[] nums, int target) {

        for(int j = 0; j < nums.length; j++)
        {
            for(int x = j+1; x < nums.length; x++)
            {
                if(nums[j] + nums[x] == target)
                {
                    return new int[]{j, x};
                }
            }
        }

        return new int[]{};
    }
}
