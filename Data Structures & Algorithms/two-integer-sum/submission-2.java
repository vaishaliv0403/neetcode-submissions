class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> a = new HashMap<>();
        int ans[]=new int[2];
        int m=0,n=0;
        for(int i=0;i<nums.length;i++){
            a.put(nums[i],a.getOrDefault(nums[i],0)+1);
        }
        boolean flag=false;
        for(int i=0;i<nums.length;i++){
            if(a.containsKey(target - nums[i]))
            {
                if(target ==2*nums[i])
                {
                    if(a.get(nums[i])>1)
                   { m=nums[i];n=m; break;}
                }
                else{
                    m=nums[i];
                    n=target - nums[i];
                }
            }
        }
        int x=0;
        for(int i=0;i<nums.length;i++){
            if(m==nums[i] || n==nums[i])
            ans[x++]=i;
        }
    
        return ans;
    }
}
