/*
Time Complexity: O(n²)
Space Complexity: O(1)
*/


class palSub {

    int pSub(String s) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {

            count += expand(s, i, i);     // Odd palindrome

            count += expand(s, i, i + 1); // Even palindrome
        }

        return count;
    }

    int expand(String s, int start, int end) {
        int count = 0;

        while (start >= 0 && end < s.length()
                && s.charAt(start) == s.charAt(end)) {

            count++;

            start--;
            end++;
        }

        return count;
    }
}

class Main {
    public static void main(String[] args) {
        String s = "aaa";

        palSub obj = new palSub();

        System.out.println(obj.pSub(s));
    }
}