/*

Find maximum.
Count frequency.
Calculate prefix sum.
Create answer array.
Traverse backwards and place elements.
------------------------------------
Time Complexity (TC): O(n + k)
- Finding maximum: O(n)
- Counting frequency: O(n)
- Prefix sum: O(k)
- Creating sorted array: O(n)
Total: O(n + k)
Space Complexity (SC): O(n + k)
- Count array: O(k)
- Answer array: O(n)
Total: O(n + k)

*/
import java.util.*;

class Main {

    public static void main(String[] args) {

        int[] arr = {1, 4, 0, 2, 1, 1};

        int n = arr.length;

        // Step 1: Find maximum element
        int max = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Step 2: Create count array
        int[] count = new int[max + 1];

        // Step 3: Count frequency
        for (int i = 0; i < n; i++) {
            count[arr[i]]++;
        }

        // Step 4: Calculate prefix sum
        for (int i = 1; i < count.length; i++) {
            count[i] = count[i] + count[i - 1];
        }

        // Step 5: Create answer array
        int[] ans = new int[n];

        // Step 6: Traverse original array backwards
        for (int i = n - 1; i >= 0; i--) {

            int position = count[arr[i]] - 1;

            ans[position] = arr[i];

            count[arr[i]]--;
        }

        // Step 7: Print sorted array
        System.out.println(Arrays.toString(ans));
    }
}
