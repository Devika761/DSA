/*
Complexity:
- Time: \(O(n^2)\) (substring creation and comparison).
- Space: \(O(n)\) for temporary strings.
*/


class Main {

    public static void main(String[] args) {

        String s = "abab";

        int maxLen = 0;

        for (int len = 1; len < s.length(); len++) {

            String prefix = s.substring(0, len);

            String suffix = s.substring(s.length() - len);

            if (prefix.equals(suffix)) {
                maxLen = len;
            }
        }

        System.out.println(maxLen);
    }
}