class Solution {
    public int[] twoSum(int[] number, int target) {
        int n=number.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(number[i]+number[j]==target){
                    return new int[]{i+1,j+1};
                }
            }
        }
        return new int[]{};
    }
}