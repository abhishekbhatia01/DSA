class Solution {
    class Pair{
        int i;
        int j;
        int dist;

        public Pair(int i, int j, int dist){
            this.i = i;
            this.j = j;
            this.dist = dist;
        }
    }
    public int[][] updateMatrix(int[][] mat) {
        Queue<Pair> q = new LinkedList<>();
        int m = mat.length;
        int n = mat[0].length;
        int dist[][] = new int[m][n];

        for(int i=0; i<m; i++){
            Arrays.fill(dist[i], -1);
        }

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(mat[i][j] == 0){
                    q.add(new Pair(i, j, 0));
                    dist[i][j] = 0;
                }
            }
        }

        while(!q.isEmpty()){
            Pair x =  q.poll();
            int i = x.i;
            int j = x.j;
            int d = x.dist;

            if(i-1 >= 0 && dist[i-1][j] == -1 && mat[i-1][j] == 1){
                dist[i-1][j] = d+1;
                q.add(new Pair(i-1, j, d+1));
            }

            if(i+1 < m && dist[i+1][j] == -1 && mat[i+1][j] == 1){
                dist[i+1][j] = d+1;
                q.add(new Pair(i+1, j, d+1));
            }

            if(j-1 >= 0 && dist[i][j-1] == -1 && mat[i][j-1] == 1){
                dist[i][j-1] = d+1;
                q.add(new Pair(i, j-1, d+1));
            }

            if(j+1 < n && dist[i][j+1] == -1 && mat[i][j+1] == 1){
                dist[i][j+1] = d+1;
                q.add(new Pair(i, j+1, d+1));
            }
        }

        return dist;
    }
}