package sw;

import java.util.Scanner;

public class SubArray02 {
    /*
     todo
      Problem Statement
      Given an array of positive integers arr of size n and a positive integer target,
      find the minimal length of a contiguous subarray whose sum is greater than or equal to target.
      If there is no such subarray, return 0.
     */
    static int minSubArrayLen(int[] arr, int target) {
        int n  = arr.length;
        if(n < 1) return 0;
        int low = 0, high = 0;
        int sum = 0;
        int minLen = Integer.MAX_VALUE;

        while(high < n){
            sum += arr[high];

            while(sum >= target){
                minLen = Math.min(minLen, high - low + 1);
                sum -= arr[low];
                low++;
            }
            high++;
        }
        return (minLen == Integer.MAX_VALUE) ? -1 : minLen;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter target here: ");
        int tar = sc.nextInt();

        int minLen = minSubArrayLen(arr, tar);
        System.out.println("Minimum Sub Array: " + minLen);
        sc.close();
    }
}
