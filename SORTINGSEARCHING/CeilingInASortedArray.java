/*
first approach:linear search 
BINARY SEARCH
Condition	Action
arr[mid] >= x	Store answer and move left
arr[mid] < x	Move right

Time Complexity: O(log n)
Auxiliary Space: O(1)
*/
class Main {

    public static int findCeil(int[] arr, int x) {

        int low = 0;
        int high = arr.length - 1;

        int ans = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] >= x) {

                ans = mid;

                high = mid - 1;
            }
            else {

                low = mid + 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 6, 6, 6, 8, 10};

        int x = 6;

        System.out.println(findCeil(arr, x));
    }
}
