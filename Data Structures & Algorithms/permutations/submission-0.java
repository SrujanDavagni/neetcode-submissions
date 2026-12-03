class Solution {
    void helper(int[] nums, int n, List<Integer> perm, List<List<Integer>> perms){
        if(perm.size() == n){
            perms.add(new ArrayList<>(perm));
            return;
        }

        for(int i = 0; i < n; i++){
            if(!perm.contains(nums[i])){
                perm.add(nums[i]);
                helper(nums, n, perm, perms);
                perm.remove(perm.size() - 1);
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> perms = new ArrayList<>();
        helper(nums, nums.length, new ArrayList<>(), perms);
        return perms;
    }
}
