class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] T = new boolean[s.length() + 1];
        Set<String> dict = new HashSet<>(wordDict);
        T[0] = true;
        for(int i=1; i<=s.length(); i++){
            for(int j = 1; j<=i; j++){
                if(T[j-1] && dict.contains(s.substring(j-1,i))){
                    T[i] = true;
                }
            }
        }
        return T[s.length()];
    }
}
