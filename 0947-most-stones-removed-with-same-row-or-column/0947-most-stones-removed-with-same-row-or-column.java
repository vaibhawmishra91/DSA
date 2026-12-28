class Solution {
    public int removeStones(int[][] stones) {

     List<List<Integer>> adj=new ArrayList<>();
     
     int n=stones.length;
     for(int i=0;i<n;i++){
        adj.add(new ArrayList<>());
     }   
     
     for(int i=0;i<n;i++){
      for(int j=i+1;j<n;j++){
        if(stones[i][0]==stones[j][0] || stones[i][1]==stones[j][1]  ){
            adj.get(i).add(j);
            adj.get(j).add(i);
        }
    }
     }
    int component=0;
    boolean[] visited=new boolean[n];

    for(int i=0;i<n;i++){
        if(!visited[i]){
            dfs(i,adj,visited);
            component++;
        }
    }

    return n-component;
    }

    public void dfs(int node,List<List<Integer>> adj,boolean[] visited){
        
        visited[node]=true;
        for(int neigh:adj.get(node)){
            if(!visited[neigh]){
           dfs(neigh,adj,visited);
            }
        }
    }
}