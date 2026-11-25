/*
Frequency counting
Steps
1. Take the first element of the array.
2. Count how many times it appears in the array.
3. Check whether its frequency is greater than n / 2.
4. If yes, return that element.
5. Repeat for the remaining elements.
6. If no majority element is found, return -1.

- Time Complexity: O(n²) – two nested loops.
- Auxiliary Space Complexity: O(1) – only a few variables are used.
*/
class Main {

    public static int majorityElement(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            int count = 0;

            for (int j = 0; j < n; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count > n / 2) {
                return arr[i];
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {1, 1, 2, 1, 3, 5, 1};

        System.out.println(majorityElement(arr));
    }
}

------------------------------------------------------------------
/*
First loop – Find candidate
1. Initialize candidate = 0 and count = 0.
2. Traverse the array.
3. If count == 0, store the current element in candidate and set count = 1.
4. If the current element equals the candidate, increase count.
5. If the current element is different, decrease count.
6. Continue until the array ends.
Second loop – Verify candidate
7. Reset count = 0.
8. Count how many times the candidate appears in the array.
9. If count > n / 2, return the candidate.
10. Otherwise, return -1.

Time Complexity (TC): O(n) – Two traversals of the array.
Space Complexity (SC): O(1) – Only a few variables are used; no extra data structure.
*/

class Main {

    public static int majorityElement(int[] arr) {

        int n = arr.length;

        // Step 1: Find the candidate
        int candidate = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (count == 0) {
                candidate = arr[i];
                count = 1;
            }

            else if (arr[i] == candidate) {
                count++;
            }

            else {
                count--;
            }
        }

        // Step 2: Verify the candidate
        count = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == candidate) {
                count++;
            }
        }

        // Step 3: Check majority condition
        if (count > n / 2) {
            return candidate;
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {1, 1, 2, 1, 3, 5, 1};

        System.out.println(majorityElement(arr));
    }
}

