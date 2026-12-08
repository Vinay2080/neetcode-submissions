class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] sol = new int[2];

        if (nums.length == 0) {
            return sol;
        }
        int start = 0, end = nums.length - 1;

        while (nums[start] <= nums[end]) {
            if (target - nums[start] == nums[end]) {
                sol[0] = start;
                sol[1] = end;
                return sol;
            } else if (target - nums[start] < nums[end]) {
                end--;
            } else {
                start++;
            }

        }
        return sol;
    }

}
