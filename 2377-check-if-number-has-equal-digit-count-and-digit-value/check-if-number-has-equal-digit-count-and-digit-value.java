class Solution {
    public boolean digitCount(String num) {
     Map<Integer,Integer> map=new HashMap<>();

     for(int i=0;i<num.length();i++){
        int x=num.charAt(i)-'0';
        map.put(x,map.getOrDefault(x,0)+1);
     }
     for (int i = 0; i < num.length(); i++) {
            if (map.getOrDefault(i,0) != num.charAt(i) - '0') {
                return false;
            }
        }
     return true;
    }
}