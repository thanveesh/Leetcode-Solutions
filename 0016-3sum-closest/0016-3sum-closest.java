class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int ans=nums[0]+nums[1]+nums[2];
        for(int i=0;i<nums.length-2;i++){
            int l=i+1;
            int r=nums.length-1;
            while(l<r){
                int s=nums[i]+nums[l]+nums[r];
                if(Math.abs(target-s)<Math.abs(target-ans)){
                    ans=s;
                }
                if(s==target){
                    return s;
                }
                else if(s<target){
                    l++;
                }
                else{
                    r--;
                }
            }
        }
        return ans;
    }
}