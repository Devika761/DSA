/*
This approach is called Jump Search (Modified Jump Search) or Optimized Linear Search using the K-Step property.
Simple explanation
1. Start with i = 0.
2. Check whether arr[i] == x.
3. If equal, return the index.
4. Otherwise, calculate the difference between x and arr[i].
5. Divide the difference by k to calculate how many steps to jump.
6. Use Math.max(1, diff / k) to ensure we always move at least one step.
7. Repeat until the element is found or the array ends.
8. If not found, return -1.

Complexity
- Time: O(n) worst case.
- Auxiliary space: O(1).
*/
class Main {

    public static int search(int[] arr, int k, int x) {

        int i = 0;

        while (i < arr.length) {

            if (arr[i] == x) {
                return i;
            }

            int val = Math.abs(x - arr[i]);

            int steps = Math.max(1, val / k);

            i = i + steps;
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {4, 5, 6, 7, 6};

        int k = 1;
        int x = 6;

        System.out.println(search(arr, k, x));
    }
}
