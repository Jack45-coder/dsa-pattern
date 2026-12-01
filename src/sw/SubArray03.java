package sw;

import java.util.Scanner;

public class SubArray03 {
    /*
      todo
       713. Subarray Product Less Than K
       You are given an array of integers nums and an integer k.
       Return the number of contiguous subarrays where the product of all the elements in the subarray is strictly less than k.
       Input: nums = [10,5,2,6], k = 100
       Output: 8
       Explanation: The 8 subarrays that have product less than 100 are:
       [10], [5], [2], [6], [10, 5], [5, 2], [2, 6], [5, 2, 6]
       Note that [10, 5, 2] is not included as the product of 100 is not strictly less than k.
     */
    static int  numSubarrayProductLessThanK(int[] nums, int k){
        int n = nums.length;
        if(k <= 1) return 0;
        int low = 0;
        int high = 0;
        int count = 0;
        int product = 1;
        for(high = 0; high<n; high++){
            product *= nums[high];
            while(product >= k){
                product /= nums[low];
                low++;
            }
            count += high -  low + 1;
        }
        return count;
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

        System.out.println("Enter K here: ");
        int k = sc.nextInt();

        int count = numSubarrayProductLessThanK(arr, k);
        System.out.println("product count of Sub Array: " + count);
        sc.close();
    }
}
