class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int sum=0;
        int max=0;

        map.put(0,-1);

        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==0)
            {
                nums[i]=-1;
            }
        }

        int right=0;

        while(right<nums.length)
        {
            sum+=nums[right];

            if(map.containsKey(sum))
            {
                max = Math.max(max, right - map.get(sum));
            }
            else
            {
                map.put(sum, right);
            }
            right++;
        }

        return max;
    }
}