class Solution {
    private List<List<Integer>> list;
    private boolean[] visiting;

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        list = new ArrayList<>(); 
        visiting = new boolean[numCourses];

        for(int i=0; i<numCourses; i++){
            list.add(new ArrayList<>());
        }

        for(int[] prereq: prerequisites){
            int course = prereq[0];
            int pre = prereq[1];
            list.get(course).add(pre);
        }

        for(int i=0; i<numCourses; i++){
            if(!dfs(i)) return false;
        }

        return true;
    }

    private boolean dfs(int c){
        if(visiting[c]) return false;
        if(list.get(c).isEmpty()) return true;

        visiting[c] = true;
        for(int pre: list.get(c)){
            if(!dfs(pre)) return false;
        }
        visiting[c] = false;
        list.get(c).clear();
        return true;
    }
}
