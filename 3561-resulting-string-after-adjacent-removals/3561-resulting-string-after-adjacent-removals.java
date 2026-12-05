class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            char curr = s.charAt(i);
            if (sb.length() > 0) {
                char last = sb.charAt(sb.length() - 1);
                int diff = Math.abs(last - curr);
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            sb.append(curr);
        }
        return sb.toString();
    }
}