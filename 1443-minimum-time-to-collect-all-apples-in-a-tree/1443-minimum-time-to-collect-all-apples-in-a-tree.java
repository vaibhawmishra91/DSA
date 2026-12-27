class Solution {
    public int minTime(int n, int[][] edges, List<Boolean> hasApple) {

      List<List<Integer>> adj=new ArrayList<>();

      for(int i=0;i<n;i++){
        adj.add(new ArrayList<>());
      }  
    
    for(int[] edge : edges){
        int u=edge[0];
        int v=edge[1];

        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    return dfs(0,-1,adj,hasApple);
    }

    public int dfs(int node,int parent,List<List<Integer>> adj,List<Boolean> hasApple){
        int totalTime =0;

        for(int neigh:adj.get(node)){
            if(neigh==parent) continue;

            int childTime =dfs(neigh,node,adj,hasApple);

            if(childTime >0 || hasApple.get(neigh)){
                totalTime+=childTime+2;
            }
        }
        return totalTime;
    }
}