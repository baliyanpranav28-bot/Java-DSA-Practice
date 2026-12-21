class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int score = 0;
        int[] freq = new int[26];
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            int index = chars.indexOf(ch);
            if (index != -1) {
                if (freq[ch - 'a'] < limits[index]) {
                    score++;
                    freq[ch - 'a']++;
                }
            }
        }
        return score;
    }
}