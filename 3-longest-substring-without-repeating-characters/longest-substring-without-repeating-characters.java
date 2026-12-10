class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        int maxlen=0;
        Set<Character> set=new HashSet<>();

        for(int right=0;right<s.length();right++){
            char c=s.charAt(right);
            if(set.contains(c)){
                while(set.contains(c)){  
                     set.remove(s.charAt(left)); 
                   left++;
                }
            }
            set.add(c);
            maxlen=Math.max( maxlen ,right - left +1);
        }
        return maxlen;
    }
}