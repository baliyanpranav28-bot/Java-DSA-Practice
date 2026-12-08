class Solution {
    public String convertToTitle(int col) {
        StringBuilder sb = new StringBuilder();
        while (col > 0) {
            int rem = (col-1) % 26;
            char ch = (char) ('A' + rem);
            sb.append(ch);

            col = (col-1)/26;
        }
        return sb.reverse().toString();
    }
}