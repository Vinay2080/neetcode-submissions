class Solution {
    public int longestConsecutive(int[] nums) {
                if (nums.length == 0) {
            return 0;
        }
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        Set<Integer> starter = new HashSet<>();
        for (int num : set) {
            if (!set.contains(num - 1)) {
                starter.add(num);
            }
        }
        int count = 0;
        int maxCount = 0;
        for (int i : starter) {
            int num = i;
            for (int j = i; j < nums.length; j++) {
                if (j == num + 1) {
                    num++;
                    count++;
                }
            }
            if (count >= maxCount) {
                maxCount = count;
            }
        }
        return maxCount;

    }
}
