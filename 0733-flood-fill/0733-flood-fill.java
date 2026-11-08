class Solution {
    int rows;
    int column;
    int originalColor;

    void dfs(int i,int j,int[][] image,int color){
    // Boundary check
    if(i<0||i>=rows || j<0 || j>=column) return;
     // Check original color
    if(image[i][j]!=originalColor) return;
    // Change color (mark as visited)
    image[i][j] = color;
    
    // Explore four directions
        dfs(i-1,j,image,color);
        dfs(i,j+1,image,color);
        dfs(i+1,j,image,color);
        dfs(i,j-1,image,color);
        
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
       rows=image.length;
       column=image[0].length;

       originalColor = image[sr][sc];

       // Avoid infinite recursion
        if(originalColor == color)
            return image;

       dfs(sr,sc,image,color);

       return image;
    }
   
}