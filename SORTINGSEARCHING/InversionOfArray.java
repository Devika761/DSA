/*
APPROACH-2 FOR LOOPS
Steps / Algorithm
1. Initialize count = 0.
2. Find the array length using arr.length.
3. Run the outer loop from i = 0 to i < n.
4. Run the inner loop from j = i + 1 to j < n.
5. Compare arr[i] > arr[j].
6. If true, increment count.
7. Return or print count.

Complexity	Value	Reason
Time	O(n²)	Two nested loops
Space	O(1)	No extra data structure
*/
class Main {
    public static void main(String[] args) {

        int[] arr = {2, 4, 1, 3, 5};

        int n = arr.length;
        int count = 0;

        // Outer loop
        for (int i = 0; i < n; i++) {

            // Inner loop
            for (int j = i + 1; j < n; j++) {

                // Check inversion condition
                if (arr[i] > arr[j]) {
                    count++;
                }
            }
        }

        System.out.println("Inversion Count: " + count);
    }
}
------------------------------------------------------------------
/*
Merge Sort with Inversion Counting
Steps
1. Divide the array into two halves using mid.
2. Recursively divide each half until every subarray contains one element.
3. Merge the two sorted halves using two pointers (i and j).
4. If arr[i] <= arr[j], copy the left element into the temporary array.
5. If arr[i] > arr[j], an inversion is found. Since the left half is sorted, all remaining elements from i to mid are greater than arr[j].
6. Add mid - i + 1 to the inversion count.
7. Copy the remaining elements and update the original array.
8. Return the total count from both halves and the merge.
Complexity
- Time Complexity: O(n log n)
- Space Complexity: O(n) – temporary array used during merging.
*/

class Main {

    static int mergeSort(int[] arr, int low, int high) {

        int count = 0;

        if (low < high) {

            int mid = (low + high) / 2;

            // Divide left half
            count += mergeSort(arr, low, mid);

            // Divide right half
            count += mergeSort(arr, mid + 1, high);

            // Merge both halves and count inversions
            count += merge(arr, low, mid, high);
        }

        return count;
    }

    static int merge(int[] arr, int low, int mid, int high) {

        int[] temp = new int[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        int count = 0;

        while (i <= mid && j <= high) {

            if (arr[i] <= arr[j]) {

                temp[k] = arr[i];
                i++;

            } else {

                temp[k] = arr[j];
                count += mid - i + 1;
                j++;
            }

            k++;
        }

        // Copy remaining left elements
        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        // Copy remaining right elements
        while (j <= high) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        // Copy sorted elements back into original array
        for (int p = 0; p < temp.length; p++) {
            arr[low + p] = temp[p];
        }

        return count;
    }

    public static void main(String[] args) {

        int[] arr = {2, 4, 1, 3, 5};

        int result = mergeSort(arr, 0, arr.length - 1);

        System.out.println("Inversion Count: " + result);
    }
}
