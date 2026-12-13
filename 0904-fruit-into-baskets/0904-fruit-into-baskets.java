import java.util.HashMap;

class Solution {
    /**
     * LeetCode 904: Fruit Into Baskets
     * Approach: Variable-Size Sliding Window + HashMap
     * Idea: Ek contiguous window dhundo jisme zyada se zyada 2 distinct (alag-alag) types ke fruits hon.
     */
    public int totalFruit(int[] fruits) {
        // HashMap hamari 2 baskets ki tarah kaam karega:
        // Key   -> Fruit ka type (unique number)
        // Value -> Current window ke andar us fruit ke pieces ki ginti (count)
        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;      // Window ka starting pointer
        int maxLen = 0;    // Ab tak mili sabse badi valid window ki length (maximum fruits)

        // Step 1: 'right' pointer se ek-ek karke window ko aage expand karo
        for (int right = 0; right < fruits.length; right++) {
            int rightFruit = fruits[right];

            // Current fruit ka count map mein 1 badhao
            // (Agar fruit pehle se hai toh purana count + 1, agar pehli baar aaya hai toh 0 + 1 = 1)
            map.put(rightFruit, map.getOrDefault(rightFruit, 0) + 1);

            // Step 2: Jab 3rd type ka fruit window mein aa jaye (map.size() > 2),
            // toh left se window ko shrink karo jab tak wapas 2 types na bachein
            while (map.size() > 2) {
                int leftFruit = fruits[left];

                // Left pointer wala sirf ek piece window se bahar ja raha hai, isliye count 1 kam karo
                // (Kyunki is fruit ke baaki pieces aage ke indices par abhi bhi window mein ho sakte hain)
                map.put(leftFruit, map.get(leftFruit) - 1);

                // Jab us fruit ka aakhiri piece bhi bahar nikal jaye (count == 0),
                // tabhi uski key ko map se remove (basket khali) karo taaki map.size() kam ho sake
                if (map.get(leftFruit) == 0) {
                    map.remove(leftFruit);
                }

                // Window ki left boundary ko ek kadam aage khiskao (ye while ke har step par chalega)
                left++;
            }

            // Step 3: Ab window valid hai (at most 2 fruit types),
            // toh current window ke total fruits (right - left + 1) se maxLen update karo
            maxLen = Math.max(maxLen, right - left + 1);
        }

        // Maximum fruits jo 2 baskets mein aa sakte hain, unhe return karo
        return maxLen;
    }
}