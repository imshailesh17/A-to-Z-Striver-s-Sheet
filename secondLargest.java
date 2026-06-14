class Solution {
    public int secondLargestElement(int[] nums) {
        int n = nums.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(nums[j]>nums[j+1]){
                    int temp = nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }
        int largest = nums[n-1];
        for(int i=n-2;i>=0;i--){
            if(nums[i]!=largest){
                return nums[i];
            }
        }
        return -1;
    }
}
