//Approach 1_DSU-O(m*n*alpha(n))
class Solution {
    int[] parent;
    int[] rank;
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent=new int[n];
        rank=new int[n];
        for(int i=0;i<n;i++)
        {
            parent[i]=i;
            rank[i]=1;
        }
        int m=requests.length;
        boolean[] res=new boolean[m];
        for(int i=0;i<m;i++)
        {
            int x=requests[i][0];
            int y=requests[i][1];

            int xParent=find(x);
            int yParent=find(y);

            boolean connect=true;
            if(xParent!=yParent)
            {
                for(int[] r:restrictions)//check for restrictions
                {
                    int u=r[0];
                    int v=r[1];

                    int uParent=find(u);
                    int vParent=find(v);
                    //current request violates a restriction
                    if((xParent==uParent && yParent==vParent) || (yParent==uParent && xParent==vParent))
                    {
                        connect=false;
                        break;
                    }

                }
            }
            if(connect)
            {
                union(x,y);
                res[i]=true;
            }
            else
            {
                res[i]=false;
            }
        }
        return res;
    }
    public int find(int x)
    {
        if(x==parent[x])
        return x;
        return parent[x]=find(parent[x]);
    }
    public void union(int x,int y)
    {
        int xParent=find(x);
        int yParent=find(y);
        if(xParent==yParent)
        return;
        if(rank[xParent]>rank[yParent])
        parent[yParent]=xParent;
        else if(rank[yParent]>rank[xParent])
        parent[xParent]=yParent;
        else
        {
            parent[yParent]=xParent;
            rank[xParent]++;
        }
    }
}