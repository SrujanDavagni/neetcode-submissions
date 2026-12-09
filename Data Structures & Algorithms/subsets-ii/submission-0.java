class Solution {
    public void helper(int[] nums, int start, List<Integer> list, HashSet<List<Integer>> hash){
        if(start == nums.length){
            hash.add(new ArrayList<>(list));
            return;
        }

        list.add(nums[start]);
        helper(nums, start + 1, list, hash);
        list.remove(list.size() - 1);
        helper(nums, start + 1, list, hash);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        HashSet<List<Integer>> hash = new HashSet<>();
        helper(nums, 0, new ArrayList<>(), hash);
        return new ArrayList<>(hash);
    }
}
