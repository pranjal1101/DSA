class Solution {
    public int[] countBits(int n) {
        int[] ans=new int[n+1];
        ans[0]=0;     
        for(int i=0;i<=n;i++){
            if(i==2) ans[2]=1;       
            if(i%2==0) ans[i]=ans[i/2];
            else ans[i]=ans[(i/2)]+1;
        }
            

        return ans;
    }
}