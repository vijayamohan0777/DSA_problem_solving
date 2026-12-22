class Solution {
      
      boolean matches(String word,String pattern){

         Map<Character,Character> wtop=new HashMap<>();
         Map<Character,Character> ptow=new HashMap<>();

         for(int i=0;i<word.length();i++){
            char w=word.charAt(i);
            char p=pattern.charAt(i);

               if(wtop.containsKey(w) && wtop.get(w) != p){
                return false;
               }
               if(ptow.containsKey(p) && ptow.get(p) != w){
                return false;
               }
               wtop.put(w,p);
               ptow.put(p,w);
         }
         return true;
      }
    public List<String> findAndReplacePattern(String[] words, String pattern) {
       // using two maps 1 to 1 mapping test
       List<String>ans=new ArrayList<>();

       for(String word: words){
          if(matches(word,pattern)){
               ans.add(word);
          }
       }
       return ans;
    }
}