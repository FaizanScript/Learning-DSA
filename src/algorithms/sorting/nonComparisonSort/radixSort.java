package algorithms.sorting.nonComparisonSort;

import java.util.Arrays;

public class radixSort {
    public static void main(String[] args) {

//        Radix Sort - Radix Sort is a non-comparative integer sorting algorithm
//          that sorts data with integer keys by grouping keys by the individual digits which share the same significant position and value.

//          Unlike comparison-based algorithms (like Quick Sort or Merge Sort), Radix Sort distributes elements into buckets based on their digits,
//          processing one digit position at a time—typically from the Least Significant Digit (LSD) to the Most Significant Digit (MSD).

//        How It Works (Step-by-Step):
//          To maintain the relative order of elements with the same digit, Radix Sort uses a stable sorting algorithm
//          (usually Counting Sort) as a subroutine for each digit pass.

//        1. Find the Maximum: Determine the largest number in the array to know the maximum number of digits (d).
//        2. Initialize Place Value: Start with the units place (exp = 1).
//        3. Stable Sort by Digit: Sort the entire array based only on the digit at the current place value ((arr[i] / exp) % 10) using Counting Sort.
//        4. Move to Next Digit: Multiply exp by 10 and repeat Step 3 until all digit positions of the maximum number are processed.

//        Example:
        int[] data = {170, 45, 75, 90, 802, 24, 2, 66};
        System.out.println("Original Array: " + Arrays.toString(data));

        radixSort(data);

        System.out.println("Sorted Array:   " + Arrays.toString(data));

    }
    // Main function to implement Radix Sort
    public static void radixSort(int[] arr) {
        if (arr == null || arr.length == 0) return;

        // 1. Find the maximum number to know the number of digits
        int max = getMax(arr);

        // 2. Do counting sort for every digit (exp = 10^i)
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortByDigit(arr, exp);
        }
    }

    // Helper function to get the maximum value in arr[]
    private static int getMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // Stable Counting Sort according to the digit represented by exp
    private static void countingSortByDigit(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10]; // Digits 0 to 9

        // Store count of occurrences of each digit
        for (int i = 0; i < n; i++) {
            int digit = (arr[i] / exp) % 10;
            count[digit]++;
        }

        // Change count[i] so it contains the actual position in output[]
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Build the output array (traverse backwards to maintain stability)
        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        // Copy the sorted numbers back into the original array
        System.arraycopy(output, 0, arr, 0, n);
    }

}
