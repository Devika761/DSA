/*
Approach name: Sorting + Median

Sort the array using Arrays.sort().
Find the median using arr[n/2].
Initialize cost = 0.
Traverse the array using a loop.
Calculate the absolute difference between each element and the median.
Add each difference to the total cost.
Return or print the cost

Time Complexity: \(O(n\log n)\) – Sorting takes \(O(n\log n)\), traversal takes \(O(n)\).
Space Complexity: \(O(1)\) auxiliary space for the algorithm, assuming an in-place sort implementation.
*/

import java.util.*;

class Main {

    public static void main(String[] args) {

        int[] arr = {1, 100, 101};

        Arrays.sort(arr);

        int n = arr.length;
        int median = arr[n / 2];

        int cost = 0;

        for (int i = 0; i < n; i++) {
            cost += Math.abs(arr[i] - median);
        }

        System.out.println(cost);
    }
}
