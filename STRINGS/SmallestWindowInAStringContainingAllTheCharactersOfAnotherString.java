/*
Time Complexity: \(O(n^2 \times 256) = O(n^2)\)
Space Complexity: \(O(256) = O(1)\)
*/


class Solution {

    public String minWindow(String s, String p) {

        if (p.length() > s.length()) {
            return "";
        }

        // Store the frequency of characters in p
        int[] freq = new int[256];

        for (int i = 0; i < p.length(); i++) {
            freq[p.charAt(i)]++;
        }

        int minLen = Integer.MAX_VALUE;
        int start = -1;

        // Starting index of the substring
        for (int i = 0; i < s.length(); i++) {

            int[] window = new int[256];

            // Ending index of the substring
            for (int j = i; j < s.length(); j++) {

                window[s.charAt(j)]++;

                boolean valid = true;

                // Check whether the current window contains
                // all required characters
                for (int k = 0; k < 256; k++) {

                    if (window[k] < freq[k]) {
                        valid = false;
                        break;
                    }
                }

                if (valid) {

                    int len = j - i + 1;

                    // Update only if we find a smaller window
                    if (len < minLen) {
                        minLen = len;
                        start = i;
                    }
                }
            }
        }

        // No valid window found
       if (start == -1) {
    return "Not matched";
}

return s.substring(start, start + minLen);
    }
    public static void main(String[] args) {

        Solution obj = new Solution();

        String s = "zoom";
        String p = "zooe";
//"zoomlazapzo", p = "oza"
        System.out.println(obj.minWindow(s, p));
    }
}



/*
Steps – Minimum Window Substring
1. If p is longer than s, return "Not matched".
2. Create a frequency array to count characters in p.
3. Use the outer loop (i) to choose the starting index.
4. Use the inner loop (j) to expand the substring.
5. Count each character in the current window.
6. Check whether the window contains all characters required by p.
7. If valid, calculate its length.
8. If it is smaller than the previous window, update minLen and start.
9. After checking all substrings, if no match is found, return "Not matched".
10. Otherwise, return the smallest substring.
Main idea: Generate all substrings → Check for a match → Find the smallest one

*/