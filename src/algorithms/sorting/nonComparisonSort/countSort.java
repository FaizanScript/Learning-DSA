package algorithms.sorting.nonComparisonSort;

public class countSort {
    public static void main(String[] args) {

//      Count Sort - Counting Sort is a non-comparison-based sorting algorithm that sorts elements by counting the occurrences of each unique value
//          in an input array and using arithmetic to place them into their correct positions.
//          Because it avoids comparing elements directly,
//          it achieves linear time complexity when the range of input values is not significantly larger than the number of elements.

//        How the Algorithm Works: (Suppose you have an input array [4, 2, 2, 8, 3, 3, 1].)
//     1. Find the maximum value: Identify the largest element in the array (8) to determine the size of your counting array.
//     2. Initialize and populate a count array: Create an array of size max + 1 filled with zeros.
//        Iterate through the input array and increment the index corresponding to each value.
//          Count array (indices 0 to 8): [0, 1, 2, 2, 1, 0, 0, 0, 1]
//     3. Compute cumulative counts (prefix sums): Modify the count array so each element stores the sum of previous counts.
//          This determines the final position of each element in the sorted output.
//            Cumulative count array: [0, 1, 3, 5, 6, 6, 6, 6, 7]
//     4. Build the output array: Iterate backward through the input array (to maintain stability).
//          Look up the value in the cumulative count array to find its sorted index, place it in the output array, and decrement its count.
//              Sorted output: [1, 2, 2, 3, 3, 4, 8]

//        Example:
        int[] arr = {4, 2, 2, 8, 3, 3, 1};

//        1. find the maximum value in the array
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }

//        2. store the frequency of each element
        int[] count = new int[max + 1];

        for (int num : arr) {
            count[num]++;
        }

//        3. Modify count[] to store cumulative sums (prefix sums)
        for (int i = 1; i <= max; i++) {
            count[i] += count[i - 1];
        }

//        4. Build the output array backwards to maintain stability
        int[] output = new int[arr.length];
        for (int i = arr.length - 1; i >= 0; i--) {
            int current = arr[i];
            output[count[current] - 1] = current;
            count[current]--;
        }

        // Copy the sorted elements back into the original array
        System.arraycopy(output, 0, arr, 0, arr.length);


    }
}
