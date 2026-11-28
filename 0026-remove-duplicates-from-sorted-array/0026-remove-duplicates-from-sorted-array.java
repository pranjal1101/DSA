class Solution {
    public int removeDuplicates(int[] nums) {
        int k=0;
        int i=0,j=1;
        while(j<nums.length){
            if(nums[i]==nums[j]){
                j++;
            }
            else{
                i++;
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=nums[i];
                j++;
            }
        }
        return i+1;
    }
}