class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            // If character already exists
            while (set.contains(s.charAt(right))) {

                set.remove(s.charAt(left));
                left++;
            }

            // Add new character
            set.add(s.charAt(right));

            // Calculate substring length
            int length = right - left + 1;

            maxLength = Math.max(maxLength, length);
        }

        return maxLength;
    }
}
