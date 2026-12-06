package self;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class TripletsSum {
    static void findTriplets(int[] arr) {
        List<List<Integer>> triplets = new ArrayList<>();
        int n = arr.length;
        if (n == 0) return;
        if(n < 3) {
            System.out.println(triplets);
            return;
        }
        Arrays.sort(arr);
        for(int i = 0; i < n-2; i++){
            if(i > 0 && arr[i] == arr[i-1]) continue;
            int low = i+1;
            int high = n-1;
            while (low < high){
                int sum = arr[i] + arr[low] + arr[high];
                if(sum == 0){
                    triplets.add(Arrays.asList(arr[i], arr[low], arr[high]));
                    low++;
                    high--;

                    while (low < high && arr[low] == arr[low-1]) {
                        low++;
                    }
                    while (low < high && arr[high] == arr[high+1]){
                        high--;
                    }
                }else if(sum > 0){
                    high--;
                }else {
                    low++;
                }
            }
        }
        System.out.println(triplets);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        findTriplets(arr);

        sc.close();
    }
}
