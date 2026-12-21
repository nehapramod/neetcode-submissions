class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<numCourses; i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        for(int[] p: prerequisites){
            int c = p[0];
            int pre = p[1];
            adj.get(pre).add(c);
            indegree[c]++;
        }

        Deque<Integer> q = new ArrayDeque<>();
        for(int i=0; i<numCourses; i++){
            if(indegree[i] == 0) q.offer(i);
        }

        int[] order = new int[numCourses];
        int i = 0;

        while(!q.isEmpty()){
            int c = q.poll();
            order[i++] = c;
            for(int course: adj.get(c)){
                indegree[course]--;
                if(indegree[course] == 0) q.offer(course);
            }
        }

        if(i == numCourses){
            return order;
        } else {
            return new int[0];
        }
    }
}
