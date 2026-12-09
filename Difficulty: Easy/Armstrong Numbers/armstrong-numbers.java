class Solution {
    public boolean armstrongNumber(int n) {
        // code here
        int cnt=0;
        int x=n;
        int original=n;
        while(n>0){
            cnt++;
            n/=10;
        }
        int sum=0;
        while(x>0){
            int ld=x%10;
            sum+=Math.pow(ld,cnt);
            x/=10;
        }
        return sum==original;
    }
}