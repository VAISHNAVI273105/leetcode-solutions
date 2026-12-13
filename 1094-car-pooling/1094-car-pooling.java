class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int ans[]=new int [1001];
        for(int i=0;i<trips.length;i++){
            int seat=trips[i][0];
            int from=trips[i][1];
            int to=trips[i][2];
            ans[from]=ans[from]+seat;
            ans[to]=ans[to]-seat;
        }
            int c=0;
            for(int i=0;i<1001;i++){
                c=c+ans[i];
                if(c>capacity){
                    return false;
                }
            }
            return true;
        }
    }
