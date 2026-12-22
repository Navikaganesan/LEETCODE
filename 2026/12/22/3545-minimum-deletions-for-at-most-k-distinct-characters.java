// Daily Challenge | https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
// Keep the k most frequent letters. Time O(n), extra space O(1).
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        java.util.Arrays.sort(freq);
        int deletions = 0;
        for (int i = 0; i < freq.length - k; i++) {
            deletions += freq[i];
        }
        return deletions;
    }
}
