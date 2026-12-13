class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int k=bookings.length;
        int ans[] =new int[n];
        for(int i=0;i<k;i++){
            int first=bookings[i][0];
            int last=bookings[i][1];
            int seat=bookings[i][2];
            ans[first-1]=ans[first-1]+seat;
            if(last<n){
                ans[last]=ans[last]-seat;
            }
        }
        for(int i=1;i<n;i++){
            ans[i]=ans[i-1]+ans[i];

        }
        return ans;
    }
}