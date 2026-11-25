class Main {
    public static void main(String[] args) {

        String s = "abcabcbb";

        int start = 0;
        int maxLength = 0;
        int maxStart = 0;

        int count[] = new int[128];

        for (int end = 0; end < s.length(); end++) {

            char ch = s.charAt(end);
            count[ch]++;

            while (count[ch] > 1) {
                count[s.charAt(start)]--;
                start++;
            }

            int length = end - start + 1;

            if (length > maxLength) {
                maxLength = length;
                maxStart = start;
            }
        }

        String result = s.substring(maxStart, maxStart + maxLength);

        System.out.println("Longest substring: " + result);
        System.out.println("Length: " + maxLength);
    }
}