class Solution {
    public String minRemoveToMakeValid(String s) {
        
        int open=0;
        char[] str=s.toCharArray();

        for(int i=0;i<str.length;i++){
             if(str[i] ==')' && open==0){
                str[i]='*';
             }else if(str[i] ==')' && open > 0){
                open--;
             }else if(str[i]=='('){
                open++;
             }
        }

        for(int i=str.length-1;i>=0;i--){
            if(str[i] == '(' && open >0){
                str[i]='*';
                open--;
            }
        }
     
        StringBuilder ans=new StringBuilder();
        for(char c: str){
            if(c!='*'){
                ans.append(c);
            }
        }
          return  ans.toString();
    }
}