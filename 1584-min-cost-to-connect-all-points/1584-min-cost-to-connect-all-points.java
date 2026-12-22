class Solution {
    public int minCostConnectPoints(int[][] points) {
      int V=points.length;

      boolean[] visited=new boolean[V];

      PriorityQueue<int[]>pq=new  PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));

      pq.add(new int[]{0,0});
      int sum=0;

      while(!pq.isEmpty()){
        int[] curr=pq.remove();
        int node=curr[0];
        int w=curr[1];

        if(visited[node]) continue;

        visited[node]=true;
        sum+=w;

        for(int next=0;next<V;next++){
            if(!visited[next]){
                int distance =
                        Math.abs(points[node][0] - points[next][0])
                        + Math.abs(points[node][1] - points[next][1]);
                pq.add(new int[]{next,distance});
            }
        }
      }
     return sum;
    }
}