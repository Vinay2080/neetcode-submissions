class Solution {
    public int maxSubArray(int[] nums) {
        int createSum; 
        int maxSum;
        createSum = maxSum = nums[0];

        for(int i = 1; i < nums.length; i++){
            createSum = Math.max(nums[i], (createSum + nums[i]));
            maxSum = Math.max(createSum, maxSum);
        }
        return maxSum;
        
    }
}
