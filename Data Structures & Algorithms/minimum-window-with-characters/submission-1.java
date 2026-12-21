class Solution {
    public String minWindow(String s, String t) {
        if(t.isEmpty() || t.length() > s.length()) return "";

        Map<Character, Integer> needMap = new HashMap<>();
        Map<Character, Integer> haveMap = new HashMap<>();
        
        //1. Fill up needMap
        for(char c: t.toCharArray()){
            needMap.put(c,needMap.getOrDefault(c,0) + 1);
        }

        int have = 0, need = needMap.size();
        int l = 0, len = Integer.MAX_VALUE, finalL = -1, finalR = -1;

        for(int r = 0; r < s.length(); r++){
            char c = s.charAt(r);
            if(needMap.containsKey(c)){
                haveMap.put(c, haveMap.getOrDefault(c,0) + 1);
                if(haveMap.get(c).equals(needMap.get(c))){
                    have++;
                }
                while(have == need){
                    if((r-l+1) < len){
                        len = r-l+1;
                        finalL = l;
                        finalR = r;
                    }
                    char lc = s.charAt(l);
                    if(haveMap.containsKey(lc)){
                        haveMap.put(lc, haveMap.get(lc) - 1);
                        if (haveMap.get(lc) < needMap.get(lc)) {
                            have--;
                        }
                    }
                    l++;
                }
            }
        }

        return len == Integer.MAX_VALUE? "" : s.substring(finalL, finalR + 1);   

    }
}
