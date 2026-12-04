class Solution {
    public void helper(int n, StringBuilder sb, int open, int close, List<String> res){
        if(open == close && open == n){
            res.add(sb.toString());
            return;
        }

        if(open < n){
            sb.append('(');
            helper(n, sb, open + 1, close, res);
            sb.deleteCharAt(sb.length() - 1);
        }

        if(close < open){
            sb.append(')');
            helper(n, sb, open, close + 1, res);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        helper(n, new StringBuilder(), 0, 0, res);
        return res;
    }
}
