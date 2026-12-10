class Solution {
    public double findMaxAverage(int[] nums, int k) {
       int left=0;
       int right=0;
       int maxsum=Integer.MIN_VALUE;
       int sum=0;
       while(right<nums.length){
        sum=sum+nums[right];
        if(right-left+1==k){
           maxsum= Math.max(maxsum,sum);
           sum=sum-nums[left];
           left++;
        }
        right++;
       }
       return (double)maxsum/k;
    }
}