class Solution {
    public int minOperations(int[] nums, int k) {
        int x=0,n=nums.length;
        for(int i=0;i<n;i++){
            x+=nums[i];
            }
        return x%k;
        
    }
}