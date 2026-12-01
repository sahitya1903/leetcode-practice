class Solution {
    public boolean canAliceWin(int n) {
        int diff=10;
        int count=0;
        while(n>=diff){
            n-=diff;
            diff--;
            count++;
        }
        return count%2!=0;
    }
}
