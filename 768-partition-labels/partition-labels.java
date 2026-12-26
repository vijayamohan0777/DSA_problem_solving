class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> ans = new ArrayList<>();

        int[] lastindex = new int[26];
        //store all character last index

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            lastindex[c - 'a'] = i;
        }

        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            //extend end until the maxlastindex of character for valid partition
            end = Math.max(end, lastindex[c - 'a']);

            if (i == end) {
                //store partition length
                ans.add(end - start + 1);
                //start to find another partition
                start = i + 1;
            }
        }
          return ans;
    }
}