class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int row=grid.length;
        int col=grid[0].length;
        int area=0,ans=0;
        boolean[][]visited=new boolean[row][col];
        //bfs
        int[][]dir={{1,0},{0,1},{-1,0},{0,-1}};
        Queue<int[]>q=new LinkedList<>();
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j]==1&!visited[i][j]){
                    q.offer(new int[]{i,j});
                    area=0;
                    visited[i][j]=true;
                    while(!q.isEmpty()){
                        int[]val=q.poll();
                        area++;
                        for(int[]d:dir){
                            int nr=val[0]+d[0];
                            int nc=val[1]+d[1];

                            if(nr<row&&nc<col&&nr>=0&&nc>=0&&grid[nr][nc]==1&&!visited[nr][nc]){
                                visited[nr][nc]=true;
                                q.offer(new int[]{nr,nc});
                            }
                        }

                    }
                    ans=Math.max(ans,area);
                }
            }
        }
        return ans;
    }
}