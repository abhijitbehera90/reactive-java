package com.com.algo;

import java.util.Arrays;

public class RotateArrayClockwise {
    public static void rotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n; // Normalize rotations

        // Step 1: Reverse entire array
        reverse(arr, 0, n - 1);

        // Step 2: Reverse first k elements
        reverse(arr, 0, k - 1);

        // Step 3: Reverse remaining n-k elements
        reverse(arr, k, n - 1);
    }

    public static void rotateLeft(int[] arr, int k) {
        int n = arr.length;
        k = k % n; // Normalize rotations

        // Step 1: Reverse first k elements
        reverse(arr, 0, k - 1);

        // Step 2: Reverse remaining n-k elements
        reverse(arr, k, n - 1);

        // Step 3: Reverse entire array
        reverse(arr, 0, n - 1);
    }



    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int k = 2;

        rotate(arr, k);
        System.out.println("Rotated array: " + Arrays.toString(arr));
        int[] arr1 = {1, 2, 3, 4, 5, 6};
        int k1 = 2;

        rotateLeft(arr1, k1);
        System.out.println("Rotated array: " + Arrays.toString(arr1));
    }
}
