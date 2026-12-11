class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            // Jab tak duplicate character set mein hai, left se remove karte jao
            while (set.contains(c)) {
                set.remove(s.charAt(left));
                left++;
            }

            // Naya character add karo aur max length update karo
            set.add(c);
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
        
}