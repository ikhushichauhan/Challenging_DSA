class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        backtrack(new StringBuilder(), res, 0, 0, n);
        return res;
        
    }
    void backtrack(StringBuilder curr, List<String> res, int open, int close, int n){
        if(curr.length()==2*n || open == n && close == n){
            res.add(curr.toString());
            return;
        }
        if(open<n){
            curr.append('(');
            backtrack(curr, res, open+1, close, n);
            curr.deleteCharAt(curr.length()-1);
        }
        if(close<open){
            curr.append(')');
            backtrack(curr, res, open, close+1, n);
            curr.deleteCharAt(curr.length()-1);
        }
    }
}