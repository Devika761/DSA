/*
Do you understand these three rules?
1. Pick → Stay at the same index.
2. Skip → Move to the next index.
3. Target reached → Store combination and backtrack.

Approach: Backtracking (Pick / Skip)
Steps:
1. Start from index 0.
2. Pick: Add the current element and subtract it from the target. Stay at the same index (reuse allowed).
3. Backtrack: Remove the last picked element after exploring that path.
4. Skip: Move to the next index using index + 1.
5. If target == 0, store the combination.
6. If target < 0 or no elements remain, stop that path.

Time Complexity (TC):O(2^{T}\times T)

Where T is the target (assuming positive integers).

Space Complexity (SC):O(T)
*/

import java.util.*;

class Main {

    static void solve(int[] arr, int index, int target,
                      ArrayList<Integer> current,
                      ArrayList<ArrayList<Integer>> result) {

        // Target reached
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Invalid condition
        if (index == arr.length || target < 0) {
            return;
        }

        // Pick current element
        current.add(arr[index]);

        solve(arr, index, target - arr[index], current, result);

        // Backtrack
        current.remove(current.size() - 1);

        // Skip current element
        solve(arr, index + 1, target, current, result);
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3};
        int target = 5;

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        solve(arr, 0, target, new ArrayList<>(), result);

        System.out.println(result);
    }
}