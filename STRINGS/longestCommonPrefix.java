class Main {

    public static String longestCommonPrefix(String[] strs) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < strs[0].length(); i++) {

            char ch = strs[0].charAt(i);

            for (int j = 1; j < strs.length; j++) {

                if (i >= strs[j].length() || strs[j].charAt(i) != ch) {
                    return result.toString();
                }
            }

            result.append(ch);
        }

        return result.toString();
    }

    public static void main(String[] args) {

     //   String[] strs = {"flower", "flow", "flight"};
            String[] strs = {"sunitha", "vijay", "vinod"};
        String output = longestCommonPrefix(strs);

        System.out.println("Longest Common Prefix: " + output);
    }
}