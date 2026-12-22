class Solution {
    public int subarraySum(int[] nums, int k) {
        int left = 0;
        int right = 0;
        int count = 0;
        int sum = 0;

        if(nums.length == 0) return 0;
        while (right < nums.length) {
            sum += nums[right];

            while (sum > k) {
                if (left <= right) {
                    sum -= nums[left];
                    left++;
                }
            }

            if (sum == k) {
                count++;
            }

            right++;
        }

        return count;
    }
}