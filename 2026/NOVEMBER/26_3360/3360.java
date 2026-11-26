class Solution {
    public boolean canAliceWin(int n) {
        int count=0;
        int alice=10;
        while(n>=alice)
        {
            n-=alice;
            alice--;
            count++;
        }
        return count%2!=0;
    }
}