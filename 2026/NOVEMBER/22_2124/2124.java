//Approach 1:O(n)
class Solution {
    public boolean checkString(String s) {
        int b=-1;
        int a=-1;
        int n=s.length();
        for(int i=0;i<n;i++)
        {
            if(s.charAt(i)=='b' && b==-1)
            {
                b=i;//first occurence of b
            }
            if(s.charAt(i)=='a')
            {
                a=i;//last occurence of a
            }
        }
        
        if(a==-1 || b==-1)
        return true;

        return a<b;
    }
}