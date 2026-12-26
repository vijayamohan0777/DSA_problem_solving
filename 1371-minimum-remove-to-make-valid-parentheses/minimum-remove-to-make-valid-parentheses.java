class Solution {
    public String minRemoveToMakeValid(String s) {
    //     char[] str=s.toCharArray();
     //    StringBuilder ans=new StringBuilder();
      
    //   int opencount=0;
    //   // left to right pass remove unmatch close ')'
    //    for(int i=0;i<str.length;i++){
    //         if(opencount == 0 && str[i] == ')'){
    //                 str[i]='#';
    //         }else if(str[i] == ')' && opencount > 0){
    //             opencount = opencount-1;
    //         }else if(str[i] == '(' ){
    //             opencount++;
    //         }
    //    }
       
    //    // right to left pass remove unmatch open'('
    //    for(int i=str.length-1;i>=0 && opencount >0 ;i--){
    //         if(str[i] == '('){
    //             str[i]='#';
    //             opencount--;
    //         }
    //    }
           
    //   for(char c: str){
    //     if(c!='#'){
    //         ans.append(c);
    //     }
    //   }
    StringBuilder ans=new StringBuilder();
    Stack<Integer> st=new Stack<>();
    Set<Integer> invalidindex=new HashSet<>();

    for(int i=0;i<s.length();i++){
        char c=s.charAt(i);
        if(c == ')' && st.isEmpty()){
            invalidindex.add(i);
        }else if(c== ')'){
            st.pop();
        }else if(c=='('){
            st.push(i);
        }
    }

    while(!st.isEmpty()){
        invalidindex.add(st.pop());
    }
      
      for(int i=0;i<s.length();i++){
        if( ! invalidindex.contains(i)){
          ans.append(s.charAt(i));
        }
      }

       return ans.toString();
    }
}