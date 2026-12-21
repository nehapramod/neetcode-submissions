class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int n: nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }

        List<Integer>[] bucket = new List[nums.length + 1];
        for(int key : map.keySet()){
            int val = map.get(key);
            if(bucket[val] == null){
                bucket[val] = new ArrayList<>();
            }
            bucket[val].add(key);
        }

        int j = 0;
        int[] res = new int[k];
        for(int i = bucket.length -1; i >= 0 && j<k; i--){
            if(bucket[i] != null){
                for(int val: bucket[i]){
                    res[j] = val;
                    j++;
                    if(j == k) break;
                }
            }
        }
        return res;
    }
}
