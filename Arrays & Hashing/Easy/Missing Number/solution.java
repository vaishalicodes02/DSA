class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int expSum = 0;
        int sum = 0;
        for(int i=n;i>=0;i--){
            expSum +=i;
        }
        for(int ele:nums){
            sum += ele;
        }
        int ans = expSum-sum;
        return ans;
    }
}