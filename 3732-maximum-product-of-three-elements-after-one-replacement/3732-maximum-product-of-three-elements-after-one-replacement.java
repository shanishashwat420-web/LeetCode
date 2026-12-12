class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long[] temp = new long[n];
        for (int i = 0; i < n; i++) {
            temp[i] = Math.abs((long) nums[i]);
        }
        Arrays.sort(temp);
        return temp[n - 1] * temp[n - 2] * 100000L;
    }
}