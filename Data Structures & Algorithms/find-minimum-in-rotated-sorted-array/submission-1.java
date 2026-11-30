class Solution {
      public int findMin(int[] nums) {

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {

            int middle = left + (right - left) / 2;

            if (nums[left] < nums[right]) {
                return nums[left];
            }

            if (nums[middle] >= nums[left]) {
                left = middle + 1;
            }
            else {
                right = middle;
            }
        }

        return nums[left];
    }
}
