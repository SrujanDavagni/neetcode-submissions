class Solution {
    public void helper(List<List<Integer>> res, List<Integer> cur, int[] nums, int start, int n){
        if(start >= n){
            res.add(new ArrayList<>(cur));
            return;
        }
        cur.add(nums[start]);
        helper(res, cur, nums, start + 1, n);
        cur.remove(cur.size() - 1);
        helper(res, cur, nums, start + 1, n);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        helper(res, new ArrayList<>(), nums, 0, nums.length);
        return res;
    }
}
