
class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        if (m > n) return false;

        // 1. s1 ke characters aur unki frequency map mein store karo
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < m; i++) {
            char c = s1.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int left = 0;
        int counter = m; // Kitne characters match hone baaki hain

        // 2. s2 par window slide karo
        for (int right = 0; right < n; right++) {
            char rChar = s2.charAt(right);

            if (map.containsKey(rChar)) {
                if (map.get(rChar) > 0) {
                    counter--;
                }
                map.put(rChar, map.get(rChar) - 1);
            }

            // Saare characters match ho gaye
            if (counter == 0) {
                return true;
            }

            // 3. Window full (size == m) hone par left se shrink karo
            while (right - left + 1 >= m) {
                char lChar = s2.charAt(left);

                if (map.containsKey(lChar)) {
                    map.put(lChar, map.get(lChar) + 1);
                    if (map.get(lChar) > 0) {
                        counter++;
                    }
                }
                left++;
            }
        }

        return false;
    }
}