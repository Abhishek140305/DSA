class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int r = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                r = Math.max(r, (nums[i] - 1) * (nums[j] - 1));
            }
        }
        return r;
    }
}