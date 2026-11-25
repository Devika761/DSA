/*
Time Complexity: O(n³) – Three nested loops.
Space Complexity: O(1) – Only one extra variable (count).
*/

class Main {

    public static void main(String[] args) {

        int[] arr = {-2, 0, 1, 3};
        int sum = 2;

        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                for (int k = j + 1; k < n; k++) {

                    if (arr[i] + arr[j] + arr[k] < sum) {
                        count++;
                    }
                }
            }
        }

        System.out.println("Count of triplets: " + count);
    }
}
------------------------------------------------------------------
/*
Approach: Sorting + Two Pointers
Simple Steps:
1. Sort the array in ascending order.
2. Fix one element using i.
3. Set left = i + 1 and right = n - 1.
4. Calculate the sum of three elements: arr[i] + arr[left] + arr[right].
5. If sum is less than target, add right - left to count and move left++.
6. Otherwise, move right--.
7. Repeat until left >= right.
8. Return count.

Complexity
- Time Complexity: O(n²) – Sorting O(n log n) + Two Pointers O(n²).
- Space Complexity: O(1) auxiliary space (excluding sorting implementation).
*/


import java.util.*;

class Main {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int sum = 10;

        Arrays.sort(arr);

        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n - 2; i++) {

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                int total = arr[i] + arr[left] + arr[right];

                if (total < sum) {
                    count += right - left;
                    left++;
                } else {
                    right--;
                }
            }
        }

        System.out.println(count);
    }
}
