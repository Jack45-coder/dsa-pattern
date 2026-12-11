package sw;

import java.util.HashMap;
import java.util.Map;

// Longest Substring with distinct character
public class LongestSubString2 {
    static int longestSubstring(String s){
        int n = s.length();
        int low = 0, high = 0;
        int res = -1;
        Map<Character, Integer> freq = new HashMap<>();
        for(high = 0; high < n; high++){
            char c = s.charAt(high);
            freq.put(c, freq.getOrDefault(c, 0) + 1);
            int len =  high - low + 1;

            while(freq.size() < len){
                char  leftChar= s.charAt(low);
                freq.put(leftChar, freq.get(leftChar) - 1);

                if(freq.get(leftChar) == 0){
                    freq.remove(leftChar);
                }
                low++;
                len = high - low + 1;
            }
            res = Math.max(res, high - low + 1);
        }

        return res;
    }
    public static void main(String[] args) {
        System.out.println(longestSubstring("abcwqaswfdgrthbxsSDqwrabadef"));
    }
}
