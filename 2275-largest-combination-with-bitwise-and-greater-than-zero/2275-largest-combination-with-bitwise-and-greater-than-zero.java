class Solution {
    public int largestCombination(int[] candidates) {
        int n=candidates.length;
        int max=0;
        for(int j=0;j<=32;j++){
            int count=0;
            for(int i=0;i<n;i++){
                if((candidates[i]&(1<<j))!=0) count++;
                max=Math.max(count,max);
            }
        }
        return max;
    }
}