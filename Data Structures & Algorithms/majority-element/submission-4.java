class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length / 2;
        int ele = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.merge(num, 1, Integer::sum);
        }

        for (Map.Entry<Integer, Integer> m : map.entrySet()) {
            if (m.getValue() > n) {
                ele = m.getKey();
                break;
            }
        }

        return ele;
    }
}