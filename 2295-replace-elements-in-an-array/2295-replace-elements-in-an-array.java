class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer>m=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            m.put(nums[i],i);
        }
        for(int[] i:operations){
            int ov=i[0];
            int nv=i[1];
            int index=m.get(ov);
            nums[index]=nv;
            m.remove(ov);
            m.put(nv,index);
        }
        return nums;
    }
}