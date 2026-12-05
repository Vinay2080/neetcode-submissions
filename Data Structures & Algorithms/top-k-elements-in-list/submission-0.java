class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       Map<Integer, Integer> map = new HashMap<>();
       for(int n: nums){
        map.put(n, map.getOrDefault(n, 0)+ 1);
       }
       List<Integer>[] list = new List[nums.length + 1];

       for(int n: map.keySet()){
        int freq = map.get(n);

        if(list[freq] == null){
            list[freq] = new ArrayList<>();
        }
        list[freq].add(n);

       }
       int []sol = new int[k];
       int idx = 0;

       for(int i = list.length - 1; i >= 0 && idx < k; i--){
        if(list[i] != null){
            for(int n: list[i]){
                sol[idx++] = n;
                if(idx == k) break;
            }
        }
       }
       return sol;

    }
}
