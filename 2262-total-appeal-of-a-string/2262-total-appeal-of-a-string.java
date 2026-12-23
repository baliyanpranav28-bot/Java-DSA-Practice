class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long result = 0;

        int[] last = new int[26];
        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        for (int i = 0; i < n; i = i + 1) {
            int ch = s.charAt(i) - 'a';
            int leftChoices = i - last[ch];
            int rightChoices = n - i;

            result = result + (long) leftChoices * rightChoices;
            last[ch] = i;
        }

        return result;
    }
}