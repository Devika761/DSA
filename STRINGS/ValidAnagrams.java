//Time Complexity
//- toCharArray() → O(n)
//- Sorting both arrays → O(n log n)
//- Arrays.equals() → O(n)
// Time Complexity: O(n log n)

1.string to char
2.sorting char []
3.comparing two chars

import java.util.Arrays;
class Main {
    public static void main(String[] args) {
        String s = "mat";
        String t = "act";

        char a[]=s.toCharArray();
        char b[]=t.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if(Arrays.equals(a,b)){
            System.out.println(true);
        }else{
            System.out.println(false);
        }
        
    }
}
--------------------------------------

// 
Remember this important concept
return inside main() means stop the entire main method immediately.

It will not execute any statements after that return.
//
Approach 2: Single frequency array (our approach)
1. Create only one count[26].
2. Increase frequency for s using ++.
3. Decrease frequency for t using --.
4. Check whether all values are zero.
Time Complexity: O(n) + O(26) = O(n)


class Main {
    public static void main(String[] args) {

        String s = "anagram";
        String t = "nagaramt";

        if (s.length() != t.length()) {
            System.out.println(false);
            return;
        }

        int count[] = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                System.out.println(false);
                return;
            }
        }

        System.out.println(true);
    }
}