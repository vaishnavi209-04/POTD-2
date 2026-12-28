class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] arr=new int[n+1];
        for(int i=0;i<n;i++)
        {
            int light=lights[i];
            if(light==0)
                continue;
            int low=Math.max(0,i-light);
            int high=Math.min(n-1,i+light);
            arr[low]++;
            arr[high+1]--;
        }
        int curr=0;
        boolean[] vis=new boolean[n];
        for(int i=0;i<n;i++)
        {
            curr+=arr[i];
            vis[i]=curr>0;
            
        }
        int res=0;
        for(int i=0;i<n;)
        {
            if(vis[i])
            {
                i++;
                continue;
            }
            res++;
            int b=Math.min(i+1,n-1);
            int c=Math.min(n-1,b+1);
            i=c+1;
        }
        return res;
    }
}