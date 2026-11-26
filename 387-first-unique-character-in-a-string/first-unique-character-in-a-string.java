class Solution {
    public int firstUniqChar(String s) {
        HashMap <Character,Integer> mp =new HashMap<>(); 
        for(char x: s.toCharArray()){
            mp.put(x,mp.getOrDefault(x,0)+1);
        }
        int i=0;
        for(char x: s.toCharArray()){
            if(mp.get(x)==1) return i;
            i++;
        }
        return -1;
    }
}