class Solution {
    public int takeCharacters(String s, int k) {
         //only 'a','b','c' in string
         int[] outcount=new int[3];
         for(char c: s.toCharArray()){
            outcount[c-'a']++;
         }

         if(outcount[0] < k|| outcount[1] < k||outcount[2] < k){
            return -1;
         }

         int left=0;
         int maxmiddlelen=0;

         for(int right=0;right<s.length();right++){
              char x=s.charAt(right);
              outcount[x-'a']--;

              while(outcount[0] < k  || outcount[1]<k || outcount[2] <k ){
                char o=s.charAt(left);

                outcount[o-'a']++;
                left++;
              }
              //max midcharcters to untouch
              maxmiddlelen=Math.max(maxmiddlelen, right-left+1);
         }
          
          //remaining outer characters
         return  s.length()-maxmiddlelen;
    }
}