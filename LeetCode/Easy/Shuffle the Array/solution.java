class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] ans = new int[nums.length];
        int k = 0;
        int i = 0;
        int j = n;
        for(int x=0;x<n;x++){
            ans[k]=nums[i];
            ans[k+1]=nums[j];
            i++;
            j++;
            k+=2;
        }
        return ans;
    }
}