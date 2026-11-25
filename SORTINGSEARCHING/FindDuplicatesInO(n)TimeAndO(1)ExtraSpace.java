/*
frequency array approach.
Steps:
1. Create a frequency array of size n, initialized with zeros.
2. Traverse the given array.
3. For every element arr[i], increment its frequency: freq[arr[i]]++.
4. Traverse the frequency array.
5. If freq[i] > 1, print i because it appears more than once.
6. Each duplicate is printed only once.

Time Complexity: O(n) – two traversals.
Space Complexity: O(n) – frequency array.
*/

class Main {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 6, 3, 6, 1};

        int n = arr.length;

        int[] freq = new int[n];

        // Count frequency of each element
        for (int i = 0; i < n; i++) {
            freq[arr[i]]++;
        }

        // Print duplicate elements
        for (int i = 0; i < n; i++) {
            if (freq[i] > 1) {
                System.out.print(i + " ");
            }
        }
    }
}