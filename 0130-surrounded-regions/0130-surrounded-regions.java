class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        boolean[][] visited = new boolean[m][n];
        Queue<int[]> q = new LinkedList<>();
        int [][] dir = {{-1,0},{0,1},{1,0},{0,-1}};
        for(int i=0;i<m;i++){
            if(board[i][0]=='O'&&!visited[i][0]){
                q.offer(new int[]{i,0});
                visited[i][0]=true;
            }
            if(board[i][n-1]=='O' && !visited[i][n-1]){
                q.offer(new int[]{i,n-1});
                visited[i][n-1]=true;
            }
        }
        for(int j=0;j<n;j++){
            if(board[0][j]=='O'&& !visited[0][j]){
                q.offer(new int[]{0,j});
                visited[0][j] = true;
            }
            if(board[m-1][j]=='O' && !visited[m-1][j]){
                q.offer(new int[]{m-1,j});
                visited[m-1][j]= true;
            }
        }
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            for(int[] x:dir){
                int nr = r+ x[0];
                int nc = c+ x[1];
                if(nr>=0 && nr<m
                && nc>=0 && nc<n
                && board[nr][nc]=='O'
                && !visited[nr][nc]){
                    q.offer(new int[]{nr,nc});
                    visited[nr][nc] = true;
                }
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='O'&&!visited[i][j]){
                    board[i][j] = 'X';
                }
            }
        }
    }
}