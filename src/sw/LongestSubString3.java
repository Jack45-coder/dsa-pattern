package sw;

// 424. Longest Repeating Character Replacement
public class LongestSubString3 {
    static int findMaxFreq(int [] a){
        int mtCnt = -1;

        for(int i=0; i<a.length; i++){
            mtCnt = Math.max(mtCnt, a[i]);
        }
        return mtCnt;
    }
    static int longestSubstring(String s, int k){
        int n = s.length();
        int low = 0, high = 0;
        int[] freq = new int[256];
        int res = Integer.MIN_VALUE;

        for(high = 0; high < n; high++){
            freq[s.charAt(high)]++;

            int mxCnt = findMaxFreq(freq);
            int len = high - low + 1;
            int diff = len - mxCnt;

            while(diff > k){
                freq[s.charAt(low)]--;
                low++;
                mxCnt = findMaxFreq(freq);
                len = high - low + 1;
                diff = len - mxCnt;
            }
            res = Math.max(res, len);
        }
        return res;
    }
    public static void main(String[] args) {
        System.out.println(longestSubstring("AABABBA", 1));
    }
}
