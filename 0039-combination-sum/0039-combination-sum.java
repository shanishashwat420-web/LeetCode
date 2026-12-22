class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(candidates, target, 0, new ArrayList<>(), ans);
        return ans;
    }

    public void solve(int[] arr, int target, int index,
                      List<Integer> current,
                      List<List<Integer>> ans) {
        if (index == arr.length) {
            if (target == 0) {
                ans.add(new ArrayList<>(current));
            }
            return;
        }
        
        if (arr[index] <= target) {
            current.add(arr[index]);
            solve(arr, target - arr[index], index, current, ans);
            current.remove(current.size() - 1);
        }
        solve(arr, target, index + 1, current, ans);
    }
}