class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((b,a)->(a[0]*a[0] + a[1]*a[1]) - (b[0]*b[0] + b[1]*b[1]));

        
        int[][] res = new int[k][2];
        for(int i = 0; i < points.length; i++){
            pq.offer(points[i]);
            if(pq.size() > k){
                pq.poll();
            }
        }
        int i = 0;
        while(!pq.isEmpty()){
            res[i++] = pq.poll();
        }

        return res;
    }
}
