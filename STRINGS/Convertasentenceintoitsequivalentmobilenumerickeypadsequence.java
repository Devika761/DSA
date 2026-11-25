/*
Create two arrays: one for keypad numbers and another for repetition counts.
Traverse the input string character by character.
If the character is a space, append 0.
Otherwise, find its keypad number and repetition count.
Append the number the required number of times.
Return the final result.

------------------

Time Complexity: O(n), where n is the length of the sentence.

Space Complexity: O(1) auxiliary space for fixed-size mappings (excluding the output string).
*/

class Solution {

    public String printSequence(String s) {

        String[] key = {
            "2", "22", "222",
            "3", "33", "333",
            "4", "44", "444",
            "5", "55", "555",
            "6", "66", "666",
            "7", "77", "777", "7777",
            "8", "88", "888",
            "9", "99", "999", "9999"
        };

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == ' ') {
                result.append("0");
            } else {
                result.append(key[ch - 'A']);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        Solution obj = new Solution();

        String s = "HEY U";

        System.out.println(obj.printSequence(s));
    }
}