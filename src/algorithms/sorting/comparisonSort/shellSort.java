package algorithms.sorting.comparisonSort;

import java.util.Arrays;

public class shellSort {
    public static void main(String[] args) {

//        Shell Sort - Shell sort is an optimization of insertion sort that allows the exchange of items that are far apart.
//          Instead of moving elements one position at a time,
//          it compares and sorts elements separated by a specific interval (called a gap) and gradually reduces that gap until it becomes 1.

//        How Shell Sort Works:
//          Standard insertion sort is very fast when an array is nearly sorted, as elements don't have to move far.
//          However, if a small element is at the very end of a large array, insertion sort must shift every element one by one to put it in place.

//        Shell sort solves this by partially sorting the array in phases:

//          1. Choose a Gap: Start with a large gap size (commonly n / 2, where n is the array length).
//          2. Gap Insertion Sort: Compare elements that are gap positions apart and swap them if they are out of order. Repeat this across the entire array.
//          3. Reduce the Gap: Divide the gap by 2 (e.g., gap = gap / 2) and repeat the gapped insertion sort.
//          4. Final Pass: Continue reducing the gap until gap = 1. At this point, the array is nearly sorted, and the final pass performs a standard insertion sort very quickly.


//        Example:

        int[] arr = {35, 33, 42, 10, 14, 19, 27, 44};

        int n = arr.length;

        // Start with a large gap, then reduce the gap by half each iteration
        for (int gap = n / 2; gap > 0; gap /= 2) {

            // Perform a gapped insertion sort for this gap size
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;

                // Shift earlier gap-sorted elements up until the correct location for arr[i] is found
                while (j >= gap && arr[j - gap] > temp) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }

                // Put temp (the original arr[i]) in its correct location
                arr[j] = temp;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
