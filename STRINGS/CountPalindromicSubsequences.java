/*
Complexity
Complexity	Value
TC	O(n² × 2ⁿ)
Auxiliary SC	O(n)

Why O(n² × 2ⁿ)?
- There are \(2^n\) subsequences.
- Reversing and comparing each subsequence takes up to O(n).
- Building the reverse using string concatenation can take O(n²) per subsequence.

*/
class Main {

    static int count = 0;

    static void sub(String s, int index, String ans) {

        // Base condition
        if (index == s.length()) {

            // Ignore empty subsequence
            if (ans.equals("")) {
                return;
            }

            // Reverse the subsequence
            String rev = "";

            for (int i = ans.length() - 1; i >= 0; i--) {
                rev = rev + ans.charAt(i);
            }

            // Check palindrome
            if (ans.equals(rev)) {
                count++;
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

        String s = "aab";

        sub(s, 0, "");

        System.out.println("Total palindromic subsequences: " + count);
    }
}

