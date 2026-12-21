class Solution {
    public String reorganizeString(String s) {
        int[] freq = new int[26];
        int n = s.length();

        for (char x : s.toCharArray()) {
            freq[x - 'a']++;
        }
        int maxcount = 0;
        int index = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > maxcount) {
                maxcount = freq[i];
                index = i;
            }
        }

        if (maxcount > (n + 1) / 2) {
            return "";
        }

        char[] res=new char[n];

        int maxidx = 0;
        while (freq[index] >0) {
            res[maxidx] = (char)(index+'a');
            maxidx = maxidx + 2;
            freq[index]--;
        }
         
         for(int i=0;i<26;i++){
          while(freq[i] > 0){
            if(maxidx >= n){
                maxidx=1;
            }
            res[maxidx]=(char)(i+'a');
            maxidx=maxidx+2 ;
            freq[i]--;
           }
         }
        
        return new String(res);
    }
}