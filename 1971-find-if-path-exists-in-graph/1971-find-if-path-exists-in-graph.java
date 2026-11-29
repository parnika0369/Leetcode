class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] x:edges){
            int u = x[0];
            int v= x[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        q.offer(source);
        visited[source] = true;
        while(!q.isEmpty()){
            int node = q.poll();
            if(node==destination){
                return true;
            }
            for(int x:adj.get(node)){
                if(visited[x]==false){
                    visited[x] = true;
                    q.offer(x);
                }
            }
        }
        return false;
    }
}