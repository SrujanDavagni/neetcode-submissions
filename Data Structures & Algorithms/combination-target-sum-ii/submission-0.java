class Solution {
    public void helper(int[] nums, int target, int start, List<Integer> ls, List<List<Integer>> list){
        if(target < 0) return;
        else if(target == 0){
            list.add(new ArrayList<>(ls));
            return;
        }
        else{
            for(int i = start; i < nums.length; i++){
                if(i > start && nums[i] == nums[i - 1]) continue;
                ls.add(nums[i]);
                helper(nums, target - nums[i], i + 1, ls, list);
                ls.remove(ls.size() - 1);
            }
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        helper(candidates, target, 0, new ArrayList<>(), res);
        return res;
    }
}
