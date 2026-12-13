class MedianFinder {
    PriorityQueue<Integer> maxh;
    PriorityQueue<Integer> minh;

    public MedianFinder() {
        maxh = new PriorityQueue<>(Collections.reverseOrder());
        minh = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        maxh.add(num);
        minh.add(maxh.poll());
        if(minh.size() > maxh.size()) maxh.add(minh.poll());
    }
    
    public double findMedian() {
        int size = maxh.size() + minh.size();
        if(size % 2 == 0){
            int val1 = maxh.peek();
            int val2 = minh.peek();
            return (val1+val2)/2.0;
        }
        return maxh.peek();
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */