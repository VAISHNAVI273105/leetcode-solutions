class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        long low=1;
        long mintime=Integer.MAX_VALUE;
        for(int x:time){
            mintime=Math.min(mintime,x);
        }
        long high=totalTrips*mintime;
        while(low<high){
            long mid=low+(high-low)/2;
            long t=gettime(time,mid,totalTrips);
            if(t>=totalTrips){
                high=mid;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    
    }
    public long gettime(int []time,long mid,long totalTrips){
        long trips=0;
        for(int x: time){
            trips=trips+(mid/x);
        }
        if(trips>totalTrips){
            return trips;
        }
        return trips;
    }
}