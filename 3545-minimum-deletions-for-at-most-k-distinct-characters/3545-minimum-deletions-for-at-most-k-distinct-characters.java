class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int n = s.length();
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            freq[ch - 'a'] = freq[ch - 'a'] + 1;
        }
        Arrays.sort(freq);
        int delete = 0;
        for (int i = 0; i < 26 - k; i = i + 1) {
            delete = delete + freq[i];
        }
        return delete;
    }
}