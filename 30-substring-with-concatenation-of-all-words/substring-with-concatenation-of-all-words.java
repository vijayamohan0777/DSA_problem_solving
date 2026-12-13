class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        int wordcount = words.length;
        int wordlength = words[0].length();
        int n = s.length();
        List<Integer> ans = new ArrayList<Integer>();

        Map<String, Integer> required = new HashMap<>();

        for (String x : words) {
            required.put(x, required.getOrDefault(x, 0) + 1);
        }

        //for all possible starting index
        for (int i = 0; i < wordlength; i++) {
            int left = i;
            int count = 0;
            Map<String, Integer> seen = new HashMap<>();
            
            for (int right = i; right + wordlength <= n; right = right + wordlength) {

                String word = s.substring(right, right + wordlength);

                // if crrent word is not required skip that word 

                if (!required.containsKey(word)) {
                    seen.clear();
                    left = right + wordlength;
                    count = 0;
                    continue;
                }
                //if its required word store in map seen

                seen.put(word, seen.getOrDefault(word, 0) + 1);
                count++;

                //when it contaims duplicate words

                while (seen.get(word) > required.get(word)) {
                    String leftword = s.substring(left, left + wordlength);

                    seen.put(leftword, seen.get(leftword) - 1);
                    count--;
                    //important to update left
                    left = left + wordlength;
                }

                //if find the possible concatination store index

                if (count == wordcount) {
                    ans.add(left);
                    String leftword = s.substring(left, left + wordlength);
                    seen.put(leftword, seen.get(leftword) - 1);
                    count--;
                    left = left + wordlength;
                }
            }

        }
        return ans;
    }
}