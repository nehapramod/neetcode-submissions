class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] res = new int[temperatures.length];
        Deque<int[]> stack = new ArrayDeque<>();

        for(int i=0; i<temperatures.length; i++){
            int t = temperatures[i];
            while(!stack.isEmpty() && stack.peek()[0] < t){
                int[] val = stack.pop();
                res[val[1]] = i-val[1];
            }
            stack.push(new int[]{t,i});
        }
        return res;
    }
}
