class Solution {
    public int reachNumber(int target) {
        target=Math.abs(target);
        int s=0;
        int st=0;
        while(s<target||(s-target)%2!=0){
            st++;
            s+=st;
        }
        return st;
    }
}