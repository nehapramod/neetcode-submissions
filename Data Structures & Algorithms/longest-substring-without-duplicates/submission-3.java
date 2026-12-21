class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int l=0;
        int len = 0;
        for(int r = l; r<s.length(); r++){
            if(!set.contains(s.charAt(r))){
                set.add(s.charAt(r));
            } else {
                while(set.contains(s.charAt(r))){
                    set.remove(s.charAt(l));
                    l++;
                }
                set.add(s.charAt(r));
            }
            len = Math.max(len, (r-l+1));
        }
        return len;
    }
}
