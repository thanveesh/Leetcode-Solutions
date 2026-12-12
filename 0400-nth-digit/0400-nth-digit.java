class Solution {
    public int findNthDigit(int n) {
        long d=1,c=9,s=1;
        while(n>d*c){
            n-=d*c;
            d++;
            c*=10;
            s*=10;
        }
        s+=(n-1)/d;
        return String.valueOf(s).charAt((int)((n-1)%d))-'0';
    }
}