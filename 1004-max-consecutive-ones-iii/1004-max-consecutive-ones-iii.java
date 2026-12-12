class Solution {
    /**
     * LeetCode 1004: Max Consecutive Ones III
     * Approach: Variable-Size Sliding Window
     * Idea: Ek window mein maximum 'k' zeros allow karo aur sabse badi valid window ki length track karo.
     */
    public int longestOnes(int[] nums, int k) {
        int left = 0;          // Window ka starting pointer
        int zerocount = 0;     // Current window ke andar total zeros ka count
        int maxLen = 0;        // Ab tak mili sabse lambi valid window ki length

        // Step 1: 'right' pointer se window ko aage expand karo
        for (int right = 0; right < nums.length; right++) {
            
            // Agar current element 0 hai, toh window ka zero count badhao
            if (nums[right] == 0) {
                zerocount++;
            }

            // Step 2: Jab zeros allowed limit 'k' se zyada ho jayein,
            // toh left se window ko shrink (chhota) karo jab tak zerocount <= k na ho jaye
            while (zerocount > k) {
                // Agar window se bahar nikalne wala element 0 hai, toh count kam karo
                if (nums[left] == 0) {
                    zerocount--;
                }
                left++; // Left boundary ko aage badhao
            }

            // Step 3: Current valid window ki length (right - left + 1) se maxLen update karo
            maxLen = Math.max(maxLen, right - left + 1);
        }

        // Sabse lambe valid subarray ki length return karo
        return maxLen;
    }
}