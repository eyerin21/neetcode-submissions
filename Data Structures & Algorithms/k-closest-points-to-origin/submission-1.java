class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int[][] ans = new int[k][2];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[0] - b[0]);
        for(int[] point : points){
            int dist = point[0] * point[0] + point[1] * point[1];
            pq.offer(new int[]{dist, point[0],point[1]});
        }
        
        for(int i=0; i<k; i++){
            int[] p = pq.poll();
            ans[i] = new int[]{p[1],p[2]};
        }
        return ans;
    }
}
