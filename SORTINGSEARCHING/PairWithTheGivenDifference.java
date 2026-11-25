/*Steps in simple terms
1. Sort the array in ascending order.
2. Initialize two pointers: i = 0 and j = 1.
3. Calculate the difference: arr[j] - arr[i].
4. If the difference equals x, return true.
5. If the difference is smaller than x, increase j.
6. If the difference is greater than x, increase i.
7. If no pair is found, return false.
time	O(n log n)
Auxiliary space	O(1) for the pointer variables
*/


import java.util.*;

class Main {

    public static boolean findPair(int[] arr, int x) {

        // Step 1: Sort the array
        Arrays.sort(arr);

        // Step 2: Initialize two pointers
        int i = 0;
        int j = 1;

        // Step 3: Traverse the array
        while (j < arr.length) {

            // Avoid comparing the same element
            if (i == j) {
                j++;
            }

            // Step 4: Check the difference
            else if (arr[j] - arr[i] == x) {
                return true;
            }

            // Difference is smaller
            else if (arr[j] - arr[i] < x) {
                j++;
            }

            // Difference is greater
            else {
                i++;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        int[] arr = {5, 20, 3, 2, 50, 80};
        int x = 78;

        boolean result = findPair(arr, x);

        System.out.println(result);
    }
}
