class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // 1. Count how often each number appears
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int n : nums){
            map.put(n, map.getOrDefault(n,0) + 1);
        }

        // 2. Buckets: index = frequency, value = numbers with that frequency
        List<Integer>[] bucket = new List[nums.length + 1];
        for(int key: map.keySet()){
            int value = map.get(key);
            if(bucket[value] == null){
                bucket[value] = new ArrayList<>();
            }
            bucket[value].add(key);
        }

        // 3. Walk from highest frequency down, collecting k numbers
        int j = 0;
        int result[] = new int[k];
        for(int i = bucket.length - 1; i >= 0 && j < k; i--){
            if(bucket[i] != null){
                for(int val: bucket[i]){
                    result[j++] = val;
                    if (j==k) break; // otherwise add all list values to result
                }
            }
        } 

        return result;
    }
}
