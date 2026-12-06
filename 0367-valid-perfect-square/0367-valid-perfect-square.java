class Solution {
    public boolean isPerfectSquare(int num) {
        int left=0;
        int right=num/2;
        if(num<2) return true;
        while(left<=right){
            int mid=left+(right-left)/2;
            long val=(long)mid*mid;
            if(val==num){
                return true;
            }
            else if(val<num){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        return false;
    }
}