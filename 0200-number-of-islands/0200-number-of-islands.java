class Solution {
    int rows;
    int cols;

    public int numIslands(char[][] grid) {
        rows=grid.length;
        cols=grid[0].length;
        
        boolean[][] visited=new boolean[rows][cols];
        int island=0;

        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(grid[i][j]=='1' && !visited[i][j]){
                    dfs(i,j,grid,visited);

                    island++;
                }
            }
            }
            return island;
        }

    public void dfs(int row,int colm,char[][] grid,boolean[][] visited){
    //out of bouund case
    if(row<0 || row>=rows || 
       colm<0 || colm>=cols || 
       grid[row][colm]=='0' || 
       visited[row][colm])  return;

    visited[row][colm]=true;

    dfs(row - 1, colm, grid, visited);
    dfs(row, colm + 1, grid, visited);
    dfs(row + 1, colm, grid, visited);
    dfs(row, colm - 1, grid, visited);


    
    }
}