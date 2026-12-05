class Solution {
    public int maxArea(int[] heights) {
       int start = 0;
       int end = heights.length - 1; 
       int area; int maxArea = 0;
       while(start < end){
        int left = heights[start];
        int right = heights[end];
        area = Math.min(left, right) * (end - start);
        if (maxArea <= area){
            maxArea = area;
        }
        if (left <= right){
            start++;
        }else{
            end--;
        }
       }
       return maxArea; 
    }
}
