class Solution {
    public long subArrayRanges(int[] nums) {
        return sum(nums,true)-sum(nums,false);
    }
    private  long sum(int[] nums, boolean isMax){
        int n=nums.length;
        int[] stack =new int[n+1];
        int t=-1;
        long ans =0;
        for(int i=0;i<=n;i++){
            while(t>=0&&(i==n||(isMax?nums[stack[t]]<=nums[i]:nums[stack[t]]>=nums[i]))){
                int mid=stack[t--];
                int l=t>=0?stack[t]:-1;
                int r=i;
                long c=(long)(mid-l)*(r-mid);
                ans+=c*nums[mid];
            }
            if(i<n){
                stack[++t]=i;
            }
        }
        return ans;
    }
}