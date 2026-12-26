class Solution {
    public String minRemoveToMakeValid(String s) {
        char[] str=s.toCharArray();

        StringBuilder ans=new StringBuilder();
      
      int opencount=0;
      // left to right pass remove unmatch close ')'
       for(int i=0;i<str.length;i++){
            if(opencount == 0 && str[i] == ')'){
                    str[i]='#';
            }else if(str[i] == ')' && opencount > 0){
                opencount = opencount-1;
            }else if(str[i] == '(' ){
                opencount++;
            }
       }
       
       // right to left pass remove unmatch open'('
       for(int i=str.length-1;i>=0 && opencount >0 ;i--){
            if(str[i] == '('){
                str[i]='#';
                opencount--;
            }
       }
           
      for(char c: str){
        if(c!='#'){
            ans.append(c);
        }
      }

      return ans.toString();
    }
}