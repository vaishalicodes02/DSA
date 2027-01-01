class Solution {
    public int addDigits(int num) {
        int last=0,sum=0;
        while(num > 9){
            sum = 0;
            while(num>0){
                last = num % 10;
                sum += last;
                num = num / 10;
            }
            num = sum;
        }
        return num;
    }
}