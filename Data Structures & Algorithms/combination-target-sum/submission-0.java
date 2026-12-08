class Solution {
    public void helper(int[] nums, int start, int target, List<Integer> ls, List<List<Integer>> ans){
        if(target == 0){
            ans.add(new ArrayList<>(ls));
            return;
        }
        if(start >= nums.length) return;

        for(int i = start; i < nums.length; i++){
            if(target < nums[i]) continue;
            ls.add(nums[i]);
            helper(nums, i, target - nums[i], ls, ans);
            ls.remove(ls.size() - 1);
        }
    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        helper(nums, 0, target, new ArrayList<>(), ans);
        return ans;        
    }
}
