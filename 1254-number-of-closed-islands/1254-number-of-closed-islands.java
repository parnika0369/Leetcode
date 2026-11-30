class Solution {
    public int closedIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int dir[][] = {{-1,0},{0,1},{1,0},{0,-1}};
        boolean[][] visited = new boolean[m][n];
        int count =0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0 && visited[i][j]==false){
                    Queue<int[]> q = new LinkedList<>();
                    boolean closed = true;
                    q.offer(new int[]{i,j});
                    visited[i][j]=true;
                    while(!q.isEmpty()){
                        int[] curr = q.poll();
                        int r = curr[0];
                        int c = curr[1];
                        if(r==0||c==0||r==m-1||c==n-1){
                            closed =false;
                        }
                        for(int[] x:dir){
                            int nr = r+x[0];
                            int nc = c+x[1];
                            if(nr>=0 && nr<m
                            && nc>=0 && nc<n
                            && grid[nr][nc]==0
                            && visited[nr][nc]==false){
                                visited[nr][nc] = true;
                                q.offer(new int[]{nr,nc});
                            }
                        }
                    }
                    if(closed==true){
                        count++;
                    }
                }
            }
        }
        return count;
    }
}