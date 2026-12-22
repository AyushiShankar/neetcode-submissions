class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int left = 0;
        int right = 0;
        int sum = 0;
        int count = 0;

        if(nums.length == 0) return 0;

        while(right < nums.length){
            sum += nums[right];

            while(sum > goal && left <= right){
                sum -= nums[left];
                left++;
            }

            if(sum == goal && left <= right){
                count++;
            }

            right++;
        }

        return count;
        
    }
}