class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<n;i++)
        {
           hm.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++)
        {
            int oldvalue=operations[i][0];
            int newvalue=operations[i][1];
            int index=hm.get(oldvalue);
            nums[index]=newvalue;
            hm.remove(oldvalue);
            hm.put(newvalue,index);
        }
        return nums;
    }
}