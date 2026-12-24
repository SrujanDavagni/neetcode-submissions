class Solution {
    private boolean isPal(String s, int i, int j){
        while(i < j){
            if(s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
    private void helper(String s, int i, List<String> list, List<List<String>> lists){
        if(i >= s.length()){
            lists.add(new ArrayList<>(list));
            return;
        }

        for(int j = i; j < s.length(); j++){
            if(isPal(s, i, j)){
                list.add(s.substring(i, j + 1));
                helper(s, j + 1, list, lists);
                list.remove(list.size() - 1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        helper(s, 0, new ArrayList<>(), res);
        return res;
    }
}
