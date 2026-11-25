/*

Variable-->	What it stores
count[]-->	Frequency of each character
maxFreq-->	Highest character frequency seen so far
maxLen-->	Longest valid substring length found so far

Time complexity: O(n), where n is the string length.

Space complexity: O(1), because the frequency array always has 26 elements.

*/


class LongestRepChar {

    int LRChar(String str, int k) {

        int count[] = new int[26];
        int start = 0;
        int maxFreq = 0;
        int maxLen = 0;

        for (int end = 0; end < str.length(); end++) {

            count[str.charAt(end) - 'A']++;

            maxFreq = Math.max(maxFreq,
                    count[str.charAt(end) - 'A']);

            if ((end - start + 1) - maxFreq > k) {

                count[str.charAt(start) - 'A']--;
                start++;
            }

            maxLen = Math.max(maxLen, end - start + 1);
        }

        return maxLen;
    }
}

class Main {
    public static void main(String[] args) {

        String s = "AABABBA";//"ABAB";
        int k = 1;//2;

        LongestRepChar c = new LongestRepChar();

        System.out.println(c.LRChar(s, k));
    }
}