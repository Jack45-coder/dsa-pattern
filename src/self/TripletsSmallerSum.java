package self;

import java.util.Arrays;
import java.util.Scanner;

public class TripletsSmallerSum {
    static int tripletsPair(int[] arr, int target){
        int ans = 0;
        int n = arr.length;
        if(n == 0) return 0;
        Arrays.sort(arr);
        for(int i = 0; i < n-2; i++){
            int low = i+1;
            int high = n-1;
            int sum = arr[i]+arr[low]+arr[high];
            while (low < high) {
                if (sum >= target) {
                    high--;
                } else { // sum < target
                    ans += high - low;
                    low++;
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter SUM here:");
        int t = sc.nextInt();

        int trip = tripletsPair(arr, t);
        System.out.println("triplets: " + trip);

        sc.close();
    }
}
