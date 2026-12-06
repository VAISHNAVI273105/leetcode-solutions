class Solution {
    public int minEatingSpeed(int[] piles, int h) {
     int left=1;
     int right=0;
     for(int x: piles){
        right=Math.max(x,right);
     }
     while(left<=right){
        int mid=left+(right-left)/2;
        long hours=time(piles,mid);
        if(hours<=h){
            right=mid-1;
        }
        else{
            left=mid+1;
        }
     }   
     return left;
    }
    public long time(int[] pile,int speed){
        long th=0;
        for(int x:pile){
            th=th+(x+speed-1)/speed;
        }
        return th;
    }
}