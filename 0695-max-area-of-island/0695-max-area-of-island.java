class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int dir[][] = {{-1,0},{0,1},{1,0},{0,-1}};
        boolean[][] visited = new boolean[m][n];
        int maxArea=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1&&visited[i][j]==false){
                    Queue<int[]> q = new LinkedList<>();
                    int area =0;
                    q.add(new int[]{i,j});
                    visited[i][j]=true;
                    while(!q.isEmpty()){
                        int[] curr = q.poll();
                        int r = curr[0];
                        int c = curr[1];
                        area++;
                        for(int[] x:dir){
                            int nr = r+x[0];
                            int nc = c+x[1];

                            if(nr>=0 && nr<m
                            && nc>=0 && nc<n
                            && visited[nr][nc]==false
                            && grid[nr][nc]==1){
                                visited[nr][nc] = true;
                                q.add(new int[]{nr,nc});
                            }
                        }
                    }
                    maxArea = Math.max(maxArea,area);
                }
            }
        }
        return maxArea;
    }
}