class Solution {
    public List<Integer> majorityElement(int[] nums) {
       List<Integer> ls=new ArrayList<>();
       HashMap<Integer,Integer> hm=new HashMap<>();
       int n=nums.length;
       int min=n/3+1;
       for(int i=0;i<n;i++)
       {
        hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        if(hm.get(nums[i])==min)
        {
            ls.add(nums[i]);
        }
        if(ls.size()==2)
        {
            break;
        }
       } 
       return ls;
    }
}