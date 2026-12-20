//Approach 1-Brute Force-O(n^2)
class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long res=0;
        for(int i=0;i<n;i++)
        {
            int max=nums[i];
            int min=nums[i];
            for(int j=i;j<n;j++)
            {
                max=Math.max(max,nums[j]);
                min=Math.min(min,nums[j]);
                res+=max-min;
            }
        }
        return res;
    }
}