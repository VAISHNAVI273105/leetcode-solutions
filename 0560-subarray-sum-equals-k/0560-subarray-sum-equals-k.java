class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int prefix=0;
        int count=0;
        for(int x:nums){
            prefix=prefix+x;
            int rem=prefix-k;
            count=count+map.getOrDefault(rem,0);
            map.put(prefix,map.getOrDefault(prefix,0)+1);
        }
        return count;
    }
}