//Approach 1-O(n)
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        int res=0;
        long sum=0;
        for(int num:nums)
        sum+=num;
        long left=0;
        long curr=Long.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            left+=nums[i];
            long diff= Math.abs(left/(i+1)-(sum-left)/Math.max(n-i-1,1));
            if(diff<curr)
            {
                curr=diff;
                res=i;
            }
        }
        return res;
    }
}