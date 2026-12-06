class Solution {
    public int[] sortedSquares(int[] nums) {
        int left=0;
        int right=nums.length-1;
        int index=nums.length-1;
        int[] res=new int[nums.length];
        while(left<=right){
            int l=nums[left]*nums[left];
            int r=nums[right]*nums[right];
            if(l>r){
                res[index]=l;
                left++;
            }
            else{
                res[index]=r;
                right--;
            }
            index--;
        }
        return res;
    }
}