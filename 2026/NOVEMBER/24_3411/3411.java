class Solution {
    public int maxLength(int[] nums) {

        int n=nums.length;
        int res=1;
        for(int i=0;i<n;i++)
        {
            int prod=nums[i];
            int currGcd=nums[i];
            int currLcm=nums[i];
            for(int j=i+1;j<n;j++)
            {

                prod*=nums[j];
                currGcd=gcd(currGcd,nums[j]);
                currLcm=lcm(currLcm,nums[j]);

                if(prod==currGcd*currLcm)
                res=Math.max(res,j-i+1);

            }
        }
        return res;
        
    }
    public int gcd(int a,int b)
    {
        if(b==0)
        return a;

        return gcd(b,a%b);
    }
    public int lcm(int a,int b)
    {
        return (a/gcd(a,b))*b;
    }

}