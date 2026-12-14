class Solution {
    public String minWindow(String s, String t) {
       
   Map<Character,Integer> required=new HashMap<>();

    for(Character x: t.toCharArray()){
       required.put(x,required.getOrDefault(x,0)+1);
     }

     int left=0;
     int minlength=Integer.MAX_VALUE;
     int formed=0;
     int requiredcount=required.size();
     int start=0;

     Map<Character,Integer> seen=new HashMap<>();

     for(int right=0;right<s.length();right++){
        Character c=s.charAt(right);
        seen.put(c,seen.getOrDefault(c,0)+1);

        if(required.containsKey(c) && seen.get(c).equals( required.get(c))){
            formed++;
        }

        while(formed == requiredcount){
           Character leftchar=s.charAt(left);

            if(right-left+1 < minlength){
                minlength=right-left+1;
                start=left;
            }
             seen.put(leftchar,seen.get(leftchar)-1);
            if( required.containsKey(leftchar) && seen.get(leftchar) < required.get(leftchar)){
                formed--;
            }
            left++;
        }
     }

     if(minlength == Integer.MAX_VALUE) return "";
     return s.substring(start,start+minlength);
    }
}