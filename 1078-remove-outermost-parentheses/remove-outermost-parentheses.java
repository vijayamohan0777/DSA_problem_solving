class Solution {
    public String removeOuterParentheses(String s) {
        // int open=0;
       StringBuilder ans=new StringBuilder();
    Stack<Character> st=new Stack<>();

        // for(char x: s.toCharArray()){
        //     if(x == '('){
        //       open++;
        //       if(open >1){
        //           ans.append(x);
        //       }
        //     }else{
        //         if(open >1){
        //            ans.append(x);
        //         }
        //         open--;
        //     }
        // }
          
          for(char x: s.toCharArray()){
            if(x=='('){
                if(!st.isEmpty()){
                  ans.append(x);
                }
                st.push(x);
            }else{
                st.pop();
            if(!st.isEmpty()){
               ans.append(x);
            }
          }
          }

        return ans.toString();
    }
}