class Solution {
    public int maxProduct(int[] nums) {
        int product = nums[0];
        int maxProduct = nums[0];

        for (int i = 1; i < nums.length; i++) {
            product = Math.max(product, nums[i] * product);
            maxProduct = Math.max(maxProduct, product);
        }

        return maxProduct;
    }
}