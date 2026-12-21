class Solution {
    public int[] findOrder(int n, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }
        int visited[]=new int[n];
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(visited[i]==0){
                if(dfs(i,adj,visited,ans)){
                    return new int[0];
                }
            }
        }
        int res[]=new int[n];
        for(int i=0;i<n;i++){
            res[i]=ans.get(n-1-i);
        }
        return res;
    }
    boolean dfs(int node,ArrayList<ArrayList<Integer>> adj,int visited[],ArrayList<Integer> ans){
        visited[node]=1;
        for(int nei:adj.get(node)){
            if(visited[nei]==1) return true;

            if(visited[nei]==0){
                if(dfs(nei,adj,visited,ans)) return true;
            }
        }
        visited[node]=2;
        ans.add(node);
        return false;
    }
}