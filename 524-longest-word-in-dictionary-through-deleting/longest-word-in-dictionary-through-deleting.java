class Solution {
    public String findLongestWord(String s, List<String> dictionary) {
        
        Set<String> p= new TreeSet<>();

        char[] str=s.toCharArray();

        for(String x:dictionary){
            int l=0;
            int r=0;
            char[] d=x.toCharArray();
            StringBuilder ans=new StringBuilder();
            while(l < str.length && r < d.length){
                if(str[l] == d[r]){
                    ans.append(str[l]);
                    l++;
                    r++;
                }else{
                    l++;
                }
            }
            if(r==d.length){
                p.add(ans.toString());
            }
        }
             
         String res="";
         int prev=0;
        for(String x:p){
           if(x.length() > prev){
              res=x;
              prev=x.length();
           }
        }
        return res;
          
    }
}