class Solution {
    public long maxProduct(int[] nums) {
        
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0) {
                nums[i] = Math.abs(nums[i]);
            }
        }

        Arrays.sort(nums);

        int n = nums.length;
        long e1 = nums[n - 1];
        long e2 = nums[n - 2];

        return e1 * e2 * 100000;
    }
}