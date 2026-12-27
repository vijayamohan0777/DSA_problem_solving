class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        // Quick pruning: valid IP length must be between 4 and 12
        if (s.length() < 4 || s.length() > 12) {
            return result;
        }
        backtrack(s, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(String s, int index, List<String> parts, List<String> result) {
        // Base case: 4 parts formed
        if (parts.size() == 4) {
            if (index == s.length()) {
                result.add(String.join(".", parts));
            }
            return;
        }

        // Try segments of length 1, 2, and 3
        for (int len = 1; len <= 3; len++) {
            if (index + len > s.length()) {
                break;
            }

            String segment = s.substring(index, index + len);
            if (isValid(segment)) {
                parts.add(segment);
                backtrack(s, index + len, parts, result);
                parts.remove(parts.size() - 1); // Backtrack
            }
        }
    }

    private boolean isValid(String segment) {
        // Leading zero check: "0" is valid, "01" or "00" is invalid
        if (segment.length() > 1 && segment.charAt(0) == '0') {
            return false;
        }
        int val = Integer.parseInt(segment);
        return val >= 0 && val <= 255;
    }
}
