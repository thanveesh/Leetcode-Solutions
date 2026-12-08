class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long s=0;
        for(int i:nums){
            s+=i;
        }
        long prefs=0;
        long mindiff=Long.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            prefs+=nums[i];
            long lavg=prefs/(i+1);
            long ravg=0;
            if(i!=n-1){
                ravg=(s-prefs)/(n-i-1);
            }
            long diff=Math.abs(ravg-lavg);
            if(diff<mindiff){
                mindiff=diff;
                ans=i;
            }
        }
        return ans;
    }
}