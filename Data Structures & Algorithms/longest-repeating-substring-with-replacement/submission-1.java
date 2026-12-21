class Solution {
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int l = 0;
        int len = 0;
        for(int r=0; r<s.length(); r++){
            count[s.charAt(r) - 'A']++;
            while((r-l+1 - maxCount(count)) > k){
                count[s.charAt(l) - 'A']--;
                l++;
            }
            len = Math.max(len,r-l+1);
        }
        return len;
    }

    private int maxCount(int[] a){
        int max = 0;
        for(int c: a){
            max = Math.max(max,c);
        }
        return max;
    }
}
