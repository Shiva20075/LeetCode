class Solution {
    public int[] singleNumber(int[] nums) {

        Arrays.sort(nums);
        int[] ans = new int[2];
        int k = 0;

        for (int i = 0; i < nums.length - 1; i += 2) {
            if (nums[i] != nums[i + 1]) {
                ans[k++] = nums[i];
                i--;
            }
        }

        if (k < 2) {
            ans[k] = nums[nums.length - 1];
        }

        return ans;
    }
}