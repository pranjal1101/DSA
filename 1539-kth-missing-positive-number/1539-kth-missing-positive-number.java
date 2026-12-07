class Solution {
    public int findKthPositive(int[] arr, int k) {
        int n=1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<=n) n++;
            else {
                k--;
                if(k==0) return n;
                n++;
                i--;
            }
        }
        return n+k-1;
    }
}