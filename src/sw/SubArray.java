package sw;

import java.util.Scanner;

public class SubArray {
    // Find Maximum Sum of any Subarray for size k;
    static int maximum(int i, int j){
        if(i > j){
            return i;
        }else {
            return j;
        }
    }
    static int maximumSubArray(int[] arr, int k) {
        if (k <= 0 || k > arr.length) {
            throw new IllegalArgumentException("Invalid window size");
        }
        int n = arr.length;
        int sum = 0;
        int low = 0, high = k-1;
        for(int i = 0; i <= high; i++) {
            sum += arr[i];
        }
        int res = sum;
        while(high < n-1){
            low++;
            high++;
            sum -= arr[low-1];
            sum += arr[high];
            res = maximum(res, sum);
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the array elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter k: ");
        int k = sc.nextInt();
        int res = maximumSubArray(arr, k);
        System.out.println("Maximum Sub Array: " + res);
        sc.close();
    }
}
