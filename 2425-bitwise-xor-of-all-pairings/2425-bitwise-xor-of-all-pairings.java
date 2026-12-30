class Solution {
    public int xorAllNums(int[] nums1, int[] nums2) {
        int n=nums1.length,m=nums2.length,ans=0;
        if(n%2!=0){
            for(int i=0;i<nums2.length;i++){
                ans^=nums2[i];
            }
        }
        if(m%2!=0){
            for(int i=0;i<nums1.length;i++){
                ans^=nums1[i];
            }
        }
        
        return ans;
    }
}