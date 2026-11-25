/*
Number of substrings = O(n²).
Time to generate/print all substrings = O(n³).
Auxiliary space = O(1), excluding generated strings and output.

*/
class Main {
    public static void main(String[] args) {

        String s = "abc";

        for (int i = 0; i < s.length(); i++) {
 /*
What happens if we use j < s.length()?
- j can only reach 2.
- substring(0, 3) will never execute, so "abc" won't print.
- substring(2, 3) will never execute, so "c" won't print.
Why j <= s.length()?
Because Java's substring(i, j) excludes the ending index.
So, to include the last character at index 2, we need j = 3.
The ending index in substring is exclusive, but our loop must allow j to reach the string length.
 */

            for (int j = i + 1; j <= s.length(); j++) {

                System.out.println(s.substring(i, j));

            }
        }
    }
}
