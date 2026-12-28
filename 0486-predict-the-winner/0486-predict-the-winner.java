// class Solution {
//     public boolean predictTheWinner(int[] nums) {
//         int n = nums.length;
//         int p1_score =0;
//         int p2_score =0;
//         for(int i=0;i<n;i+=2){
//             p1_score+=nums[i];
//         }
//         for(int i =1;i<n;i+=2){
//             p2_score+=nums[i];
//         }
//         if(p1_score>=p2_score) return true;
//         else
//         return false;
//     }
// }

class Solution {
    public boolean predictTheWinner(int[] nums) {
        return scoreDiff(nums, 0, nums.length - 1) >= 0;
    }

    private int scoreDiff(int[] nums, int left, int right) {
        if (left == right) {
            return nums[left];
        }

        int pickLeft = nums[left] - scoreDiff(nums, left + 1, right);
        int pickRight = nums[right] - scoreDiff(nums, left, right - 1);

        return Math.max(pickLeft, pickRight);
    }
}