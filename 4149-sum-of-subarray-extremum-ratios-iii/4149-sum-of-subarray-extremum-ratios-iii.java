class Solution {
    public long extremumRatioSum(int[] nums) {
        long count = 0;
        int n = nums.length;
        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && nums[i] == nums[j]) {
                j++;
            }
            long len = j - i;
            count += (len * (len + 1)) / 2;
            i = j;
        }
        return count;
    }
}