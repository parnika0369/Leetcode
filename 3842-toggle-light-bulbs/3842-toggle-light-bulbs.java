class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        boolean[] visited = new boolean[101];
        List<Integer> ans = new ArrayList<>();
        for(int i=0;i<n;i++){
            int x = bulbs.get(i);
            if(visited[x]==false){
                visited[x] = true;
                // ans.add(x);
            }
            else{
                visited[x] = false;
            }
        }
        for(int i=0;i<101;i++){
            if(visited[i]==true){
                ans.add(i);
            }
        }
        return ans;
    }
}