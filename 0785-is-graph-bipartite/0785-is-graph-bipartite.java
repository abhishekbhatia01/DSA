class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] clr = new int[n];

        Arrays.fill(clr, -1);

        for(int i=0; i<n; i++){
            if(clr[i] == -1){
                if(!bfs(graph, clr, i)){
                    return false;
                }
            }
        }

        return true;
    }

    public boolean bfs(int[][] graph, int[] clr, int s){
        Queue<Integer> q = new LinkedList<>();
        q.add(s);
        clr[s] = 0;

        while(!q.isEmpty()){
            int x = q.poll();

            for(int nbr : graph[x]){
                if(clr[nbr] == -1){
                    clr[nbr] = 1-clr[x];
                    q.add(nbr);
                }
                else if(clr[nbr] == clr[x]){
                    return false;
                }
            }
        }

        return true;
    }
}