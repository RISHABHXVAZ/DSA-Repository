class Solution {
    class Pair{
        int node;
        double dist;
        Pair(int n, double dist){
            this.node = n;
            this.dist = dist;
        }
    }
    double bfs(int src, int dst, List<List<Pair>> adj){
        boolean[] vis = new boolean[adj.size()];
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(src, 1));
        vis[src] = true;
        while(!q.isEmpty()){
            Pair p = q.poll();
            int node = p.node;
            double w = p.dist;
            if(node == dst) return w;
            for(Pair it: adj.get(node)){
                if(!vis[it.node]){
                    vis[it.node] = true;
                    q.add(new Pair(it.node, it.dist*w));
                }
            }
        }

        return -1;
    }
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Integer> mpp = new HashMap<>();
        List<List<Pair>> adj = new ArrayList<>();
        int idx = 0;
        for(int i = 0; i < equations.size(); i++){
            String u = equations.get(i).get(0);
            String v = equations.get(i).get(1);
            if(!mpp.containsKey(u)) mpp.put(u, idx++);
            if(!mpp.containsKey(v)) mpp.put(v, idx++);
        }

        for(int i = 0; i < mpp.size(); i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < equations.size(); i++){
            int node1 = mpp.get(equations.get(i).get(0));
            int node2 =  mpp.get(equations.get(i).get(1));
            adj.get(node1).add(new Pair(node2, values[i]));
            adj.get(node2).add(new Pair(node1, 1.0/values[i]));
        }

        double[] ans = new double[queries.size()];
        for(int i = 0; i < ans.length; i++){
            String u = queries.get(i).get(0);
            String v = queries.get(i).get(1);
            if(!mpp.containsKey(u) || !mpp.containsKey(v)){
                ans[i] = -1;
                continue;
            }
            ans[i] = bfs(mpp.get(u),mpp.get(v),adj);
        }

        return ans;
    }
}