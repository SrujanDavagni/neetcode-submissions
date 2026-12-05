class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int n = points.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        for(int i = 0; i < n; i++){
            int x = points[i][0];
            int y = points[i][1];
            int dist = (x * x + y * y);
            pq.offer(new int[]{dist, x, y});
            while(pq.size() > k) pq.poll();
        }
        int[][] res = new int[k][2];
        int i = 0;
        while(!pq.isEmpty()){
            int[] point = pq.poll();
            res[i][0] = point[1];
            res[i][1] = point[2];
            i++;
        }
        return res;
    }
}
