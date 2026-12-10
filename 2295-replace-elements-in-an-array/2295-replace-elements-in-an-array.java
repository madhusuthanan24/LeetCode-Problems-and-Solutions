class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int k[]:operations){
            int oldval=k[0];
            int newval=k[1];
            int index=map.get(oldval);
            nums[index]=newval;
            map.remove(oldval);
            map.put(newval,index);
        }
        return nums;
    }
}