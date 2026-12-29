class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int Max = 0;
        int Count = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                Count += 1;
            }
            else{
                Max = Math.max(Max, Count);
                Count = 0;
            }
        }
        return Math.max(Max,Count);
    }
}