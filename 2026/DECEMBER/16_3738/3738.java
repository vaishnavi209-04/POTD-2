class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        if(n==1)
            return 1;

        int[] left=new int[n];
        int[] right=new int[n];

        left[0]=1;
        int res=1;
        for(int i=1;i<n;i++)
            {
                if(nums[i]>=nums[i-1])
                    left[i]=left[i-1]+1;
                else
                    left[i]=1;
                res=Math.max(res,left[i]);
            }
        right[n-1]=1;
        for(int i=n-2;i>=0;i--)
            {
                if(nums[i]<=nums[i+1])
                    right[i]=right[i+1]+1;
                else
                    right[i]=1;
            }
        

        for(int i=0;i<n;i++)
            {
                int leftLen=(i>0)?left[i-1]:0;
                int rightLen=(i<n-1)?right[i+1]:0;
                if(i>0 && i<n-1)
                {
                    if(nums[i-1]<=nums[i+1])
                        res=Math.max(res,leftLen+1+rightLen);
                    else
                    {
                        res=Math.max(res,leftLen+1);
                        res=Math.max(res,rightLen+1);
                    }
                }
                else if(i==0)
                    res=Math.max(res,rightLen+1);
                else
                    res=Math.max(res,leftLen+1);
            }
        return res;
    }
}