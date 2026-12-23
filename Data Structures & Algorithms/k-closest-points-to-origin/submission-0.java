class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int[][] res = new int[k][];
        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));
        for(int[] point: points){
            int x = point[0], y = point[1];
            int d = (x*x) + (y*y);
            heap.offer(new int[]{d,x,y});
        }
        for(int i=0; i<k; i++){
            int[] point = heap.poll();
            res[i] = new int[]{point[1],point[2]}; 
        }

        return res;
    }
}
