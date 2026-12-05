class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            int target = -nums[i];
            Set<Integer> set = new HashSet<>();
            for(int j = i + 1; j < nums.length; j++){
                int b = nums[j];
                int needed = target - b;
                if(set.contains(needed)){
                    List<Integer> list = Arrays.asList(nums[i], b, needed);
                    Collections.sort(list);
                    if(!result.contains(list)){
                        result.add(list);
                    }
                }
                    set.add(b);
            }
        }
        return result;

    }
}
