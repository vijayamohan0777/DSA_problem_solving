class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        int maxlen=0;
        
        char[] arr=s.toCharArray();
        Set<Character> set=new HashSet<>();
        for(int right=0;right<s.length();right++){

           while(set.contains(arr[right])){
             set.remove(arr[left]);
             left++;
           }
           set.add(arr[right]);
           maxlen=Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}