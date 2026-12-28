class Solution {
    public int removeDuplicates(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            if(map.containsKey(nums[i]))
            map.put(nums[i],map.get(nums[i])+1);
            else
            map.put(nums[i],1);
        }
        int k=0;
        

        for(int i : nums)
       {
         if(map.containsKey(i))
          {
             nums[k] = i;
             k++;
            map.remove(i);
           }
         }
        return k;
    }
}