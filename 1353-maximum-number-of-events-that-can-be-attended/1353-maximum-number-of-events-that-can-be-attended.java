class Solution {
    public int maxEvents(int[][] events) {
        int n = events.length;
        Arrays.sort(events, (a,b) -> Integer.compare(a[0], b[0]));
        int day = 0;
        int attended = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int i = 0;
        while(i < n || !pq.isEmpty()){
            if(pq.isEmpty()){
                day = events[i][0];
            }

            while(i < n && events[i][0] <= day){
                pq.add(events[i][1]);
                i++;
            }

            pq.poll();
            day++;
            attended++;

            while(!pq.isEmpty() && pq.peek() < day){
                pq.poll();
            }
        }
        return attended;
    }
}