package sw;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FruitsIntoBaskets {
    static int totalFruit(int[] fruits) {
        int n  = fruits.length;
        int low = 0;
        int high = 0;
        Map<Integer, Integer> freq = new HashMap<>();
        int res = -1;

        for(high = low; high < n; high++){
            int fruit = fruits[high];
            freq.put(fruit, freq.getOrDefault(fruit, 0) + 1);

            while(freq.size() > 2){
                int leftFruit = fruits[low];
                freq.put(leftFruit, freq.get(leftFruit) - 1);

                if(freq.get(leftFruit) == 0){
                    freq.remove(leftFruit);
                }
                low++;
            }

            if(freq.size() <= 2){
                int len = high - low + 1;
                res = Math.max(res, len);
            }
        }

        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] fruits = new int[n];
        for (int i = 0; i < n; i++) {
            fruits[i] = sc.nextInt();
        }
        System.out.println(totalFruit(fruits));

        sc.close();
    }
}
