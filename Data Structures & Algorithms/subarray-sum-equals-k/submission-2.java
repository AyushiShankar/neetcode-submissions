class Solution {
    public int subarraySum(int[] nums, int k) {
        int left = 0;
        int right = 0;
        int count = 0;
        int sum = 0;
        
        HashMap<Integer, Integer> map = new HashMap<>();
  map.put(0, 1);
        if (nums.length == 0)
            return 0;

        while (right < nums.length) {
            sum += nums[right];

            if(map.containsKey(sum - k)){
                count += map.get(sum-k);
            }

            map.put(sum, map.getOrDefault(sum, 0)+1);

            right++;
        }

        return count;
    }
}