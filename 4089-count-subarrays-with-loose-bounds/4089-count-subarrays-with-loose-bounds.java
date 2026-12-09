class Solution {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        long count = 0;
        int lastInvalid = -1;

        for(int i=0; i<nums.length; i++){
            if(nums[i] <  minK || nums[i]>maxK){
                lastInvalid = i;
                
            }
            count += i - lastInvalid;
        }
        return count;
        
        
    }
}