class Main {

    public static void main(String[] args) {

        String s = "geeksforgeeks";

        int count[] = new int[26];

        // Step 1: Count characters
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            count[ch - 'a']++;
        }

        // Step 2: Print duplicate characters
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (count[ch - 'a'] > 1) {

                System.out.println(ch + " = " + count[ch - 'a']);
               //it make sure the repeated charcters wonot print again and again
                count[ch - 'a'] = 0;
            }
        }
    }
}