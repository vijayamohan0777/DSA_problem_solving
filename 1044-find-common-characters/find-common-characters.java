class Solution {
    int[] minfreq = new int[26];

    public List<String> commonChars(String[] words) {
        Arrays.fill(minfreq, Integer.MAX_VALUE);

        for (String word : words) {
            int[] currfreq = new int[26];
            for (char c : word.toCharArray()) {
                currfreq[c - 'a']++;
            }
            for (int i = 0; i < 26; i++) {
                minfreq[i] = Math.min(minfreq[i], currfreq[i]);
            }
        }

        List<String> ans = new ArrayList<>();

        for (int i = 0; i < 26; i++) {
            while (minfreq[i] > 0) {
                ans.add(String.valueOf((char) (i + 'a')));
                minfreq[i]--;
            }
        }
        return ans;
    }
}