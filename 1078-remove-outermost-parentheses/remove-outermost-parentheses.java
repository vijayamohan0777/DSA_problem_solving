class Solution {
    public String removeOuterParentheses(String s) {
        int open=0;
       StringBuilder ans=new StringBuilder();

        for(char x: s.toCharArray()){
            if(x == '('){
              open++;
              if(open >1){
                  ans.append(x);
              }
            }else{
                if(open >1){
                   ans.append(x);
                }
                open--;
            }
        }
        return ans.toString();
    }
}