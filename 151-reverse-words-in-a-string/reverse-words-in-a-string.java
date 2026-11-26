class Solution {
    public String reverseWords(String s) {
        String[] str = s.trim().split("\\s+");

        String rev = "";

        for (int i = str.length - 1; i >= 0; i--) {
            if (i == 0) {
                rev += str[i];
            } else {
                rev += str[i] + " ";
            }
        }

        return rev;
    }
}