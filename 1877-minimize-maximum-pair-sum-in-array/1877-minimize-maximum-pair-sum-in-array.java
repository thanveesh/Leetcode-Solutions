class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int maxs=0;
        int l=0;
        int r=nums.length-1;
        while(l<r){
            int t=nums[l]+nums[r];
            if(t>maxs){
                maxs=t;
            }
            l++;
            r--;
        }
        return maxs;
    }
}