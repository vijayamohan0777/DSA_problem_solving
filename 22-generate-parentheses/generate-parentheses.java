class Solution {

    void  solve(int n,int open,int close,String currentans,List<String> ans){

        if(currentans.length() == 2*n){
            ans.add(currentans);
            return ;
        }

        if(open < n){
            solve(n,open +1,close,currentans+"(",ans);
        }
        if(close < open){
            solve(n,open ,close +1,currentans+")",ans);
        }
    }
    public List<String> generateParenthesis(int n) {
         
        String currentans="";
        List<String> ans=new ArrayList<>();
        int open=0;
        int close=0;

        solve(n,open,close,currentans,ans);

        return ans;
    }
}