
/*
Time Complexity (TC)
O(n × 2ⁿ)

Why?
- Every character has 2 choices: Include or Skip.
- For n characters, total subsequences = \(2^n\).
- Creating/printing each subsequence can take up to O(n).
Therefore, TC = O(n × 2ⁿ).
Space Complexity (SC)
O(n) auxiliary space.

Why?
- Recursion depth can go up to n.
- Each recursive call uses stack space.
- The maximum depth is n.
Complexity	Answer
TC	O(n × 2ⁿ)
SC	O(n)

Remember: If we count only recursive calls and 
ignore string creation and printing, the time complexity is O(2ⁿ).

*/




class Main {

    static void sub(String s, int index, String ans) {

        if (index == s.length()) {

            if (ans.equals("")) {
                System.out.println("Empty string");
            } else {
                System.out.println(ans);
            }

            return;
        }

        // Include current character
        sub(s, index + 1, ans + s.charAt(index));

        // Skip current character
        sub(s, index + 1, ans);
    }

    public static void main(String[] args) {

        String s = "abc";

        sub(s, 0, "");
    }
}
