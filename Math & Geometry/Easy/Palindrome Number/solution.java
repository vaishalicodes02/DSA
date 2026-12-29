class Solution {
    public boolean isPalindrome(int x) {
        int original = x;
        int temp = x;
        int rem = 0;
        if(x < 0){
            return false;
        }
        int rev = 0;
        while(temp > 0){
            rem = temp % 10;
            rev = rev * 10 + rem;
            temp = temp / 10;
        }
        return original == rev;
    }
}