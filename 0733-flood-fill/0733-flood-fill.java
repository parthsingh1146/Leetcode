class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        Deque<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[] {sr , sc});
        int[][] dir = {
            {1,0},
            {-1,0},
            {0,1},
            {0,-1}
        };
        int startColor = image[sr][sc];
        if (startColor == color) return image;
        image[sr][sc] = color;
        while(!queue.isEmpty()){
            int[] curr = queue.poll();
            for(int[] d : dir){
                int nr = curr[0] + d[0];
                int nc = curr[1] + d[1];
                if(nr >= 0 && nr < image.length && nc >= 0 && nc < image[nr].length && (image[nr][nc] == startColor) && image[nr][nc] != color){
                    image[nr][nc] = color;
                    queue.offer(new int[]{nr , nc});
                }
            }
        }
        return image;
    }
}