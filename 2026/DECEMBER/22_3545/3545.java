class Solution {
    public int minDeletion(String s, int k) {
        int[] arr=new int[26];
        for(char ch:s.toCharArray())
            {
                arr[ch-'a']++;
            }
        List<Integer> list=new ArrayList<>();
        for(int num:arr)
            {
                if(num>0)
                    list.add(num);
            }
        if(list.size()<=k)
            return 0;
        Collections.sort(list);
        int res=0;
        for(int i=0;i<list.size()-k;i++)
            {
                res+=list.get(i);
            }
        return res;
    }
}