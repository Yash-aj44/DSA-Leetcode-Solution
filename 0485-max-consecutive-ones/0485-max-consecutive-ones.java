class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int maxcount = 0;

        for(int right =0;right<nums.length;right++){
            if(nums[right]==1){
                count++;
            }
            else{
                count = 0;

            }
            maxcount = Math.max(maxcount,count);
        }
        return maxcount;
        
    }
}