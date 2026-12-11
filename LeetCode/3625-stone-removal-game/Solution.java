class Solution {
    public boolean canAliceWin(int n) {
        int st=10;
        boolean alice=true;
        
        while(n >= st){
            n -= st;
            st--;
            alice = !alice;
        }
        
        return !alice;
    }
}
