//Approach 1-O(n)- find two biggest numbers and multiply them with 10^5
class Solution {
    public long maxProduct(int[] nums) {
        long a=0;
        long b=0;
        for(int num:nums)
        {
            long n=Math.abs(num);
            if(n>a)
            {
                b=a;
                a=n;
            }
            else if(n>b)
            {
                b=n;
            }
        }
    
        return a*b*(long) Math.pow(10,5);
    }
}