class Solution {
    public int mySqrt(int x) {
        if(x<2) return x;//this is becoz lesser values have sqrt as the same number nearer;
        int left=1;
        int right=x/2;
        while(left<=right){
            int mid=left+(right-left)/2;
            long sq=(long)mid*mid;
            if(sq==x) return mid;
            else if(x>sq){
                left=mid+1;
            }
            else{
                right=mid-1;
            }

        }
        return right;
    }
}