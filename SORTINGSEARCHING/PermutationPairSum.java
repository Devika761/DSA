/*
greedy approach.
We make the best choice at the current step instead of trying every possible combination.
Time Complexity: O(n log n)
*/


import java.util.*;

class Main {

    public static void main(String[] args) {

        int[] a = {2, 1, 3};
        int[] b = {7, 8, 9};
        int k = 10;

        Arrays.sort(a);
        Arrays.sort(b);

        int n = a.length;
        boolean result = true;

        for (int i = 0; i < n; i++) {

            int sum = a[i] + b[n - 1 - i];

            if (sum < k) {
                result = false;
                break;
            }
        }

        System.out.println(result);
    }
}
