class KthLargest {
    int[] nums;
    int k;
    PriorityQueue<Integer> pq;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.pq = new PriorityQueue<>();

        for(int num : nums){
            add(num);
        }
    }
    
    public int add(int val) {
        pq.offer(val);
        while(!pq.isEmpty() && pq.size() > k){
            pq.poll();
        }
        return pq.peek();
    }
}
