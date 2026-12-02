class GraphBipartile {
    public boolean isBipartite(int[][] graph) {
        int color[]=new int[graph.length];
        for(int i=0;i<color.length;i++){
            color[i]=-1;
        }
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<graph.length;i++){
            if(color[i]==-1){
                boolean result=checkBipartite(graph,i,color,q);
                if(result==false){
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean checkBipartite(int[][] graph,int curr,int color[], Queue<Integer>q){
        q.add(curr);
        color[curr]=0;
        while(!q.isEmpty()){
            int currEle=q.remove();
            for(int conn:graph[currEle]){
                if(color[conn]==-1){
                    int nextColor=color[currEle]==0?1:0;
                    color[conn]=nextColor;
                    q.add(conn);
                }else if(color[conn]==color[currEle]){
                    return false;
                }
            }
        }
        return true;
    }
}