class Solution {
    public int search(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;
        int mid;
        int pivot;

        while (start < end) {
            mid = start + (end - start) / 2;
            if (nums[mid] > nums[end]) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }
        pivot = start;
        int index2;
        int index = binarySearch(0, pivot - 1, nums, target);
        if (index == -1) {
            index2 = binarySearch(pivot, nums.length - 1, nums, target);
        } else {
            return index;
        }
        return index2;

    }

    public int binarySearch(int start, int end, int[] nums, int target) {
        int mid;
        while (start <= end) {
            mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }

}
