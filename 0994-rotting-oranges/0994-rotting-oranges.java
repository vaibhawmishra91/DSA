class Solution {
    public int orangesRotting(int[][] grid) {
    
    Queue<int[]> q=new LinkedList<>();
   int freshcount=0;
    int row=grid.length;
    int col=grid[0].length;

   for(int i=0;i<row;i++){
    for(int j=0;j<col;j++){
        if(grid[i][j]==1) freshcount++;

        if(grid[i][j]==2) q.add(new int[]{i,j});
    }
   }
   if(freshcount==0) return 0;
   int time=0;

   while(!q.isEmpty()){
    int size=q.size();

    // Process one level = one minute
    for(int i=0;i<size;i++){
        int[] rotLocation=q.remove();
        int r=rotLocation[0];
        int c=rotLocation[1];

        int[][] neigh={{r-1,c},{r,c+1},{r+1,c},{r,c-1}};

        for(int[] move : neigh){
            int nr=move[0];
            int nc=move[1];

            // check outof bound and visited,rotten
            if(nr<0 ||nr>=row || nc<0 || nc >=col || grid[nr][nc]!= 1) continue;

            q.offer(new int[]{nr,nc});
            grid[nr][nc]=2; //mark visited 
            freshcount--;
            if(freshcount==0) return time+1;
        }
        }
    time++;
   }
    return freshcount==0? time :-1;
    }
}