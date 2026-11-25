/*For the Longest Palindromic Substring problem, we use a technique called:

Expand Around Center

A palindrome can have:
- An odd number of characters: bab
- An even number of characters: bb
*/

/*
Complexity
- Time Complexity: \(O(n^2)\)
- Space Complexity: \(O(1)\)
*/


class Solution {

    int maxLength = 0;
    int startIndex = 0;

    public String longestPalindrome(String s) {

        for (int i = 0; i < s.length(); i++) {

            // Odd-length palindrome
            expand(s, i, i);

            // Even-length palindrome
            expand(s, i, i + 1);
        }

        return s.substring(startIndex, startIndex + maxLength);
    }

    void expand(String s, int start, int end) {

        while (start >= 0 && end < s.length()
                && s.charAt(start) == s.charAt(end)) {

            int length = end - start + 1;

            if (length > maxLength) {
                maxLength = length;
                startIndex = start;
            }

            start--;
            end++;
        }
    }
}

class Main {
    public static void main(String[] args) {

        String s = "babad";

        Solution obj = new Solution();

        System.out.println(obj.longestPalindrome(s));
    }
}
