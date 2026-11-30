package two.pointers;

import java.util.Scanner;

public class RemoveDuplicates {
    static void printArr(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"\t");
        }
    }
    public static int removeDuplicates(int[] nums) {
         int k = 2;
         for(int i = 2; i < nums.length; i++){
             if(nums[i] != nums[k-2]){
                 nums[k]  = nums[i];
                 k++;
             }
         }

        return k;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println(removeDuplicates(arr));


        sc.close();
    }
}
