class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        q.offer(0);
        visited[0]=true;
        int count = 1;
        while(!q.isEmpty()){
            int node = q.poll();
            for(int x:rooms.get(node)){
                if(visited[x]==false){
                    visited[x] = true;
                    count++;
                    q.offer(x);

                }
            }
        }
        return count==n;
    }
}