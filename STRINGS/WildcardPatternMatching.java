/*
Complexity:
- Time: \(O(n+m)\)
- Space: \(O(1)\)
Where n = text length and m = pattern length.

Remember these four cases:
1. Same character → Move both pointers.
2. ? → Match one character and move both.
3. * → Remember its position.
4. Mismatch → Go back to the last * and let it match one more character.
*/



class Solution {

    public boolean wildCard(String txt, String pat) {

        int i = 0;
        int j = 0;

        int star = -1;
        int match = 0;

        while (i < txt.length()) {

            if (j < pat.length() &&
                (txt.charAt(i) == pat.charAt(j) || pat.charAt(j) == '?')) {

                i++;
                j++;
            }

            else if (j < pat.length() && pat.charAt(j) == '*') {

                star = j;
                match = i;
                j++;
            }

            else if (star != -1) {

                j = star + 1;
                match++;
                i = match;
            }

            else {
                return false;
            }
        }

        while (j < pat.length() && pat.charAt(j) == '*') {
            j++;
        }

        return j == pat.length();
    }
}

class Main {
    public static void main(String[] args) {

        Solution obj = new Solution();

        String txt = "baaabab";//"abcde";
        String pat = "ab*b";//"a?c*";

        System.out.println(obj.wildCard(txt, pat));
    }
}