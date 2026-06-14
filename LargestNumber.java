class Solution {
    public int largestElement(int[] nums) {
        int l = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>l){
                l=nums[i];
            }
        }
        return l;
    
    }
}
