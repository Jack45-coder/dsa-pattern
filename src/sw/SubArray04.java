package sw;

/*
    713. Subarray Product Less Than K
    Input: nums = [10,5,2,6], k = 100
    Output: 8
    Explanation: The 8 subarrays that have product less than 100 are:
   [10], [5], [2], [6], [10, 5], [5, 2], [2, 6], [5, 2, 6]
   Note that [10, 5, 2] is not included as the product of 100 is not strictly less than k.
 */

import java.util.Scanner;

public class SubArray04 {
    static int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k <= 1) return 0;
        int n = nums.length;
        int low = 0, high = 0;
        int prod = 1;
        int res = 0;

        while(high < n){
            prod *= nums[high];

            while(prod >= k){
                prod /= nums[low];
                low++;
            }
            if(prod < k){
                res += high - low + 1;
            }
            high++;
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of an array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter product of an array: ");
        int k = sc.nextInt();

        System.out.println(numSubarrayProductLessThanK(arr, k));
    }
}
