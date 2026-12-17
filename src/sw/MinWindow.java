package sw;

import java.util.HashMap;
import java.util.Map;

/*
76. Minimum Window Substring
Hard
Topics
premium lock icon
Companies
Hint
Given two strings s and t of lengths m and n respectively, return the minimum window substring of s such that every character in t (including duplicates) is included in the window. If there is no such substring, return the empty string "".

The testcases will be generated such that the answer is unique.
* */
public class MinWindow {
    static String minWindow(String S, String T) {
        Map<Character, Integer> freqMap = new HashMap<>();

        for(int i = 0; i < T.length(); i++) {
            char ch = T.charAt(i);
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }
        int uniqueCharCount = freqMap.size();
        int low = 0, high = 0;
        int startIndex = 0;
        int minLen = Integer.MAX_VALUE;
        int n = S.length();

        while (high < n){
            //Expansion Phase
            char ch = S.charAt(high);
            if(freqMap.containsKey(ch)){
                freqMap.put(ch, freqMap.get(ch) - 1);

                if(freqMap.get(ch) == 0){
                    uniqueCharCount--;
                }
            }

            // Shrinking Phase
            while(uniqueCharCount == 0) {

                int len = high - low + 1;

                if(len < minLen) {
                    minLen = len;
                    startIndex = low;
                }

                 ch = S.charAt(low);

                if(freqMap.containsKey(ch)) {
                    freqMap.put(ch, freqMap.get(ch) + 1);

                    if(freqMap.get(ch) > 0) {
                        uniqueCharCount++;
                    }
                }

                low++;
            }
            high++;
        }

        if (minLen == Integer.MAX_VALUE) {
            return "";
        }

        return S.substring(startIndex, startIndex + minLen);
    }
    public static void main(String[] args) {
        String S = "ADOBECODEBANC";
        String T = "ABC";

        System.out.println(minWindow(S, T));
    }
}
